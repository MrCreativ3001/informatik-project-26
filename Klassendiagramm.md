# Klassendiagramm – Tiny Remote Tanks (erster Entwurf)

Dieses Dokument ist der erste Entwurf (siehe „Entwurfsphase“ im Arbeitsblatt *Softwareentwicklung*).
Es zeigt alle Klassen, die es **schon gibt**, und dazu, was sie im **fertigen Spiel** haben müssten.
Klassen, die es noch nicht gibt, sind mit `<<neu>>` markiert.

**Ziel des fertigen Spiels:**

- Panzer werden per Tastatur über eine Karte gesteuert (lokal mehrere Spieler an einer Tastatur)
- Panzer haben Leben und können sich gegenseitig abschießen
- Ein Leaderboard speichert die besten Spieler
- Booster (Power-Ups) liegen auf der Karte und können eingesammelt werden
- Später: Steuerung über das Handy (Server + Webseite)

---

## 1. Substantiv-Verb-Methode

| Substantiv | Verben | Modellierung als |
| --- | --- | --- |
| Spiel / Fenster | startet, wechselt Bildschirm | → Klasse `ClientApp` |
| Bildschirm (Menü, Spiel, Leaderboard) | wird angezeigt, wird beendet | → Klasse `Scene` + Unterklassen |
| Spieler | hat Farbe, hat Tasten | → Enum `Player` |
| Panzer | fährt, dreht sich, schießt, wird getroffen, sammelt ein | → Klasse `Tank` |
| Leben | wird abgezogen, kann 0 sein | → Attribut von `Tank` |
| Geschoss | fliegt, trifft | → Klasse `Bullet` |
| Booster | liegt auf der Karte, wird eingesammelt, wirkt eine Zeit lang | → Klasse `PowerUp` + Enum `PowerUpType` |
| Karte | hat Wände, hat Startpunkte | → Klasse `GameMap` |
| Wand | blockiert | → Klasse `Wall` |
| Explosion | wird angezeigt, verschwindet | → Klasse `Explosion` |
| Tastatureingabe | wird gedrückt, wird losgelassen | → `Input` / `KeyboardInput` |
| Tastenbelegung | gehört zu einem Spieler | → Record `KeyBindings` |
| Leaderboard | wird gespeichert, wird geladen, wird angezeigt | → Klasse `Leaderboard` |
| Eintrag (Name, Siege, Kills) | wird hinzugefügt | → Record `LeaderboardEntry` |
| Bilder | werden geladen | → Klasse `Assets` |

---

## 2. Client – Anwendung und Szenen

```mermaid
classDiagram
    direction TB

    class ClientApp {
        -JFrame frame
        -Assets assets
        -Scene scene
        -Leaderboard leaderboard
        +main(String[] args)$ void
        +setScene(Scene scene) void
        +getAssets() Assets
        +getLeaderboard() Leaderboard
    }

    class Scene {
        <<abstract>>
        +destroy()* void
    }

    class MainMenuScene {
        -ClientApp app
        -JButton startLocalButton
        -JButton leaderboardButton
        -JSpinner playerCountSpinner
        +onLokalSpielen(ActionEvent e) void
        +onLeaderboardAnzeigen(ActionEvent e) void
        +destroy() void
    }

    class GameScene {
        -ClientApp app
        -Dimension size
        -List~GameObject~ objects
        -List~GameObject~ objectsToAdd
        -GameMap map
        -Map~Player,KeyboardInput~ keyboardInputs
        -int playerCount
        -float lastUpdateSeconds
        -float powerUpSpawnTimer
        -boolean gameOver
        -setup() void
        -update(float deltaSeconds) void
        -draw(Graphics2D g) void
        -drawHud(Graphics2D g) void
        -checkCollisions() void
        -spawnPowerUp() void
        -checkGameOver() void
        +keyPressed(KeyEvent e) void
        +keyReleased(KeyEvent e) void
        -applyInput(Input input) void
        +addObject(GameObject object) void
        +getObjects() List~GameObject~
        +getTanks() List~Tank~
        +getMap() GameMap
        +destroy() void
    }

    class GameOverScene {
        <<neu>>
        -ClientApp app
        -Player winner
        -List~Tank~ results
        -JTextField nameField
        -JButton saveButton
        -JButton backButton
        +onSpeichern(ActionEvent e) void
        +onZurueck(ActionEvent e) void
        +destroy() void
    }

    class LeaderboardScene {
        <<neu>>
        -ClientApp app
        -JButton backButton
        #paintComponent(Graphics g) void
        +onZurueck(ActionEvent e) void
        +destroy() void
    }

    class Assets {
        +BufferedImage explosionImage
        +Map~Player,BufferedImage~ tankImages
        +Map~Player,BufferedImage~ bulletImages
        +Map~PowerUpType,BufferedImage~ powerUpImages
        +BufferedImage wallImage
        +BufferedImage backgroundImage
        -loadMultipleTanks(Map images, String prefix)$ void
        -loadImage(String path)$ BufferedImage
    }

    class Leaderboard {
        <<neu>>
        -List~LeaderboardEntry~ entries
        -String filePath
        +addResult(String name, int kills, boolean won) void
        +getTop(int count) List~LeaderboardEntry~
        +load() void
        +save() void
    }

    class LeaderboardEntry {
        <<record>>
        +String name
        +int wins
        +int kills
    }

    class Consts {
        +int TANK_WIDTH$
        +int TANK_HEIGHT$
        +float KEYBOARD_TURN_SPEED_RADIANS_PER_SECOND$
        +float TANK_SPEED$
        +int TANK_MAX_HEALTH$
        +float SHOOT_COOLDOWN_SECONDS$
        +float BULLET_SPEED$
        +int BULLET_DAMAGE$
        +float POWERUP_SPAWN_INTERVAL_SECONDS$
    }

    class Utils {
        +float PI$
        +getFileAsStream(String path)$ InputStream
        +logInfo(String text)$ void
        +logDebug(String text)$ void
        +getTimeSeconds()$ float
    }

    JPanel <|-- Scene
    Scene <|-- MainMenuScene
    Scene <|-- GameScene
    Scene <|-- GameOverScene
    Scene <|-- LeaderboardScene

    ClientApp "1" --> "1" Scene : scene
    ClientApp "1" --> "1" Assets : assets
    ClientApp "1" --> "1" Leaderboard : leaderboard
    Leaderboard "1" --> "*" LeaderboardEntry : entries

    MainMenuScene --> ClientApp : app
    GameScene --> ClientApp : app
    GameOverScene --> ClientApp : app
    LeaderboardScene --> ClientApp : app
```

---

## 3. Client – Spielobjekte

```mermaid
classDiagram
    direction TB

    class GameObject {
        <<abstract>>
        #float x
        #float y
        #int width
        #int height
        -boolean removed
        +update(GameScene scene, float deltaSeconds)* void
        +draw(Graphics2D g, Assets assets)* void
        +getBounds() Rectangle
        +intersects(GameObject other) boolean
        +remove() void
        +isRemoved() boolean
    }

    class Tank {
        -Player player
        -float angleRadians
        -float angleSpeedRadiansPerSecond
        -float throttle
        -int health
        -int maxHealth
        -float speed
        -float shootCooldown
        -float timeSinceLastShot
        -boolean wantsToShoot
        -int kills
        -Map~PowerUpType,Float~ activeBoosts
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +setThrottle(float throttle) void
        +setRotation(float angleRad) void
        +setRotationSpeed(float speed) void
        +setWantsToShoot(boolean shoot) void
        -shoot(GameScene scene) void
        +damage(int amount, Tank attacker) void
        +heal(int amount) void
        +isDestroyed() boolean
        +applyPowerUp(PowerUpType type) void
        -updateBoosts(float deltaSeconds) void
        +hasBoost(PowerUpType type) boolean
        +addKill() void
        +getPlayer() Player
        +getHealth() int
        +getKills() int
    }

    class Bullet {
        <<neu>>
        -Tank owner
        -float angleRadians
        -float speed
        -int damage
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +onHit(Tank target) void
        +getOwner() Tank
    }

    class PowerUp {
        <<neu>>
        -PowerUpType type
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +collect(Tank tank) void
        +getType() PowerUpType
    }

    class PowerUpType {
        <<enumeration>>
        SPEED
        RAPID_FIRE
        DAMAGE
        SHIELD
        HEAL
        -float durationSeconds
        +getDurationSeconds() float
    }

    class Wall {
        <<neu>>
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
    }

    class Explosion {
        <<neu>>
        -float lifetimeSeconds
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
    }

    class GameMap {
        <<neu>>
        -int width
        -int height
        -List~Wall~ walls
        -Map~Player,Point~ spawnPoints
        +getWalls() List~Wall~
        +getSpawnPoint(Player player) Point
        +getRandomFreePosition() Point
        +isBlocked(Rectangle bounds) boolean
    }

    class Player {
        <<enumeration>>
        P1
        P2
        P3
        P4
        -int index
        +allPlayers()$ Player[]
        +fromIndex(int index)$ Player
        +getColorName() String
        +getIndex() int
        +getKeyBindings() KeyBindings
    }

    class KeyBindings {
        <<record>>
        +int forwardKey
        +int backwardKey
        +int leftKey
        +int rightKey
        +int shootKey
    }

    class Input {
        <<interface>>
        +player() Player
        +applyInput(Tank tank) void
    }

    class KeyboardInput {
        <<record>>
        +Player player
        +boolean forward
        +boolean backward
        +boolean turnClockwise
        +boolean turnCounterClockwise
        +boolean shoot
        +applyInput(Tank tank) void
    }

    GameObject <|-- Tank
    GameObject <|-- Bullet
    GameObject <|-- PowerUp
    GameObject <|-- Wall
    GameObject <|-- Explosion
    Input <|.. KeyboardInput

    GameScene "1" --> "*" GameObject : objects
    GameScene "1" --> "1" GameMap : map
    GameScene "1" --> "*" KeyboardInput : keyboardInputs
    GameMap "1" --> "*" Wall : walls

    Tank "1" --> "1" Player : player
    Bullet "*" --> "1" Tank : owner
    PowerUp "*" --> "1" PowerUpType : type
    Player ..> KeyBindings
    Input ..> Tank : steuert
```

---

## 4. Server & Common – Fernsteuerung (später)

Nur grobe Skizze, passend zu [JSON Pakete](./jsonPakete.md). Die Pakete liegen in `common`,
weil Client und Server beide sie kennen müssen.

```mermaid
classDiagram
    direction TB

    class Server {
        -int port
        -Map~String,Lobby~ lobbies
        +main(String[] args)$ void
        +start() void
        +onMessage(ClientConnection con, String json) void
        +createLobby(ClientConnection host) Lobby
        +joinLobby(String code, ClientConnection con) Lobby
    }

    class Lobby {
        <<neu>>
        -String code
        -ClientConnection host
        -Map~Player,ClientConnection~ remotes
        +addRemote(ClientConnection con) Player
        +forwardInput(InputPacket packet) void
        +close() void
    }

    class ClientConnection {
        <<neu>>
        -WebSocket socket
        +send(Packet packet) void
        +close() void
    }

    class Packet {
        <<interface>>
        +toJson() String
        +fromJson(String json)$ Packet
    }

    class CreateLobbyPacket {
        <<record>>
    }
    class JoinLobbyPacket {
        <<record>>
        +String lobbyCode
    }
    class InputPacket {
        <<record>>
        +int playerIndex
        +float joystickX
        +float joystickY
        +boolean shoot
    }

    Server "1" --> "*" Lobby : lobbies
    Lobby "1" --> "*" ClientConnection : remotes
    Packet <|.. CreateLobbyPacket
    Packet <|.. JoinLobbyPacket
    Packet <|.. InputPacket
```

Auf der Client-Seite käme dann noch ein `RemoteInput implements Input` dazu, das ein `InputPacket`
auf einen `Tank` anwendet – genau wie `KeyboardInput`. Dadurch muss `GameScene` nicht wissen,
woher die Eingabe kommt. (`Common.test()` ist nur ein Platzhalter und fällt später weg.)

---

## 5. Übersicht: Was ist da, was fehlt?

| Klasse | Status | Aufgabe (Verantwortlichkeit) | Was noch fehlt |
| --- | --- | --- | --- |
| `ClientApp` | vorhanden | Fenster öffnen, Szenen wechseln | `leaderboard` + Getter |
| `Scene` | vorhanden | Oberklasse aller Bildschirme | – |
| `MainMenuScene` | vorhanden | Startmenü | Leaderboard-Button, Spieleranzahl |
| `GameScene` | vorhanden | Spielschleife, Eingaben, Zeichnen | Karte, mehrere Spieler, Kollisionen, HUD (Leben), Power-Ups spawnen, Spielende |
| `GameOverScene` | **neu** | Sieger anzeigen, Name eingeben | alles |
| `LeaderboardScene` | **neu** | Bestenliste anzeigen | alles |
| `Assets` | vorhanden | Bilder laden | Geschoss-, Power-Up-, Wandbilder; `image` → `explosionImage` umbenennen |
| `Leaderboard` | **neu** | Ergebnisse speichern/laden (Datei) | alles |
| `LeaderboardEntry` | **neu** | ein Eintrag (Name, Siege, Kills) | alles |
| `Consts` | vorhanden | feste Spielwerte | Geschwindigkeit, Leben, Cooldown, Schaden … |
| `Utils` | vorhanden | Hilfsfunktionen | – |
| `GameObject` | vorhanden | Oberklasse aller Spielobjekte | Position, Hitbox, `intersects`, `remove` |
| `Tank` | vorhanden | fahren, drehen, schießen, Schaden nehmen | Leben, Schießen, Booster, Kills |
| `Bullet` | **neu** | fliegt geradeaus, trifft Panzer/Wände | alles |
| `PowerUp` | **neu** | liegt auf Karte, wird eingesammelt | alles |
| `PowerUpType` | **neu** | Art des Boosters + Dauer | alles |
| `Wall` | **neu** | Hindernis auf der Karte | alles |
| `Explosion` | **neu** | kurze Animation bei Treffer/Zerstörung | alles |
| `GameMap` | **neu** | Wände und Startpunkte | alles |
| `Player` | vorhanden | Spielernummer + Farbe | Tastenbelegung |
| `KeyBindings` | **neu** | Tasten eines Spielers (z. B. WASD+Leertaste, Pfeiltasten+Enter) | alles |
| `Input` | vorhanden | Schnittstelle für Eingaben | – |
| `KeyboardInput` | vorhanden | Tastatur → Panzer | `shoot` |
| `Server` | vorhanden (leer) | Websocket-Server für Handy-Steuerung | alles (später) |
| `Common` | vorhanden (Platzhalter) | gemeinsamer Code | wird durch Pakete ersetzt |

---

## 6. Anwendungsfall: Ein Panzer schießt (Objektspiel)

| Ablauf | Beteiligte Klassen |
| --- | --- |
| Benutzer drückt die Schusstaste | `GameScene` → `KeyboardInput` |
| `KeyboardInput`: „Panzer, du willst schießen.“ | `KeyboardInput` → `Tank` |
| `Tank` prüft Cooldown und erzeugt ein Geschoss | `Tank` → `Bullet`, `GameScene.addObject()` |
| `Bullet` fliegt und berührt einen anderen Panzer | `Bullet` → `Tank.damage()` |
| Leben des getroffenen Panzers ist 0 → Explosion, Schütze bekommt Kill | `Tank` → `Explosion`, `Tank.addKill()` |
| Nur noch ein Panzer übrig → Spielende | `GameScene` → `GameOverScene` → `Leaderboard` |
