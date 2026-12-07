# Klassendiagramm – Tiny Remote Tanks (aktueller Stand)

Dieses Diagramm zeigt **eins zu eins den aktuellen Code** des Spiels, mit allen Klassen, Attributen und Methoden, wie sie im Projekt stehen.
Der erste Entwurf mit den geplanten Klassen (Leaderboard, Booster, Server, …) steht weiterhin in [Klassendiagramm.md](Klassendiagramm.md).

Alle Klassen liegen im Paket `de.informatik.project.client` bzw. `de.informatik.project.client.game`.

**Legende:** `+` public · `-` private · `#` protected · `$` static · `*` abstract

---

## 1. Anwendung und Szenen

Paket `de.informatik.project.client`

```mermaid
classDiagram
    direction TB

    class ClientApp {
        -JFrame frame
        -Assets assets
        -Scene scene
        +ClientApp()
        +main(String[] args)$ void
        +setScene(Scene scene) void
        +getAssets() Assets
    }

    class Scene {
        <<abstract>>
        +destroy()* void
        +getPreferredSize() Dimension
    }

    class MainMenuScene {
        -ClientApp app
        -String[][] CONTROLS$
        +MainMenuScene(ClientApp app)
        +onStart(ActionEvent e) void
        #paintComponent(Graphics graphics) void
        -drawControls(Graphics2D g, int x, int y, int width, int height) void
        -drawCentered(Graphics2D g, String text, int centerX, int y) void
        -drawShadowed(Graphics2D g, String text, int x, int y) void
        +destroy() void
    }

    class GameScene {
        -ClientApp app
        -List~GameObject~ objects
        -List~GameObject~ newObjects
        -List~GameObject~ removedObjects
        -HomeButton homeButton
        -long lastUpdateMillis
        -KeyboardInput p1Input
        -KeyboardInput p2Input
        +GameScene(ClientApp app)
        -onMouseMoved(MouseEvent e) void
        -onHome() void
        -setup() void
        -addTile(TileType type, int x, int y) void
        -updateObjects(float deltaSeconds) void
        +addObject(GameObject object) void
        +removeObject(GameObject object) void
        +objects() Iterable~GameObject~
        -drawObjects(Graphics2D g) void
        +onPlayerDied(Tank _tank) void
        #paintComponent(Graphics g) void
        +keyPressed(KeyEvent event) void
        +keyReleased(KeyEvent event) void
        +keyTyped(KeyEvent e) void
        -onKeyEvent(KeyEvent event, boolean isDown) void
        -applyInput(Input input) void
        +destroy() void
    }

    class WinScene {
        -ClientApp app
        -Player winner
        +WinScene(ClientApp app, Player winner)
        +onMenu(ActionEvent e) void
        #paintComponent(Graphics graphics) void
        +destroy() void
    }

    class StartButton {
        -Image bullet
        -Image explosion
        +StartButton(String text, Image bullet, Image explosion)
        #paintComponent(Graphics graphics) void
    }

    class Assets {
        +Image icon
        +Image sand
        +Image explosion
        +Image[] explosionFrames
        +Image heartFull
        +Image heartHalf
        +Image heartEmpty
        +Map~Player,Image~ tankImages
        +Map~Player,Image~ bulletImages
        +Map~TileType,Image~ wallImages
        +Assets()
        -loadMultipleImages(Map~Player,Image~ images, String prefix, String suffix, boolean firstLetterIsCapatilized)$ void
    }

    class Utils {
        +getFileAsStream(String path)$ InputStream
        +loadImage(String path)$ Image
        +logInfo(String text)$ void
        +logDebug(String text)$ void
        +getTimeMillis()$ long
        +isColliding(float x1, float w1, float x2, float w2)$ boolean
    }

    class Consts {
        +int WINDOW_WIDTH$ = 1280
        +int WINDOW_HEIGHT$ = 720
        +int TANK_WIDTH$ = 100
        +int TANK_HEIGHT$ = 100
        +float TANK_UNITS_PER_SECOND$ = 70
        +float TANK_SHOOT_COOLDOWN_SECONDS$ = 1
        +int TANK_START_HEALTH$ = 6
        +float HEALTHBAR_MARGIN_PERCENTAGE$ = 0.1
        +float HEALTHBAR_SPACING_PERCENTAGE$ = 0.4
        +float HEALTHBAR_Y_POSITION_PERCENTAGE$ = 0.8
        +int BULLET_WIDTH$ = 20
        +int BULLET_HEIGHT$ = 20
        +float BULLET_UNITS_PER_SECOND$ = 440
        +int EXPLOSION_SIZE$ = 50
        +float EXPLOSION_DURATION_SECONDS$ = 0.3
        +int TILE_SIZE$ = 100
        +float KEYBOARD_TURN_SPEED_RADIANS_PER_SECOND$ = π
    }

    class JPanel {
        <<Swing>>
    }
    class JButton {
        <<Swing>>
    }
    class KeyListener {
        <<interface>>
    }

    JPanel <|-- Scene
    Scene <|-- MainMenuScene
    Scene <|-- GameScene
    Scene <|-- WinScene
    KeyListener <|.. GameScene
    JButton <|-- StartButton

    ClientApp "1" --> "1" Scene : scene
    ClientApp "1" --> "1" Assets : assets

    MainMenuScene --> ClientApp : app
    GameScene --> ClientApp : app
    WinScene --> ClientApp : app

    MainMenuScene ..> StartButton : erzeugt
    WinScene ..> StartButton : erzeugt
    MainMenuScene ..> GameScene : startet
    GameScene ..> WinScene : bei Sieg
    GameScene ..> MainMenuScene : Home-Knopf
    WinScene ..> MainMenuScene : zum Menü
```

---

## 2. Spielobjekte

Paket `de.informatik.project.client.game`

```mermaid
classDiagram
    direction TB

    class GameObject {
        <<abstract>>
        #float x
        #float y
        #float width
        #float height
        +GameObject(float x, float y, float width, float height)
        +update(GameScene scene, float deltaSeconds)* void
        +draw(Graphics2D g, Assets assets)* void
        +move(GameScene scene, float moveX, float moveY) void
        -tryMoveX(GameScene scene, float moveX) float
        -tryMoveY(GameScene scene, float moveY) float
        +isCollidingWith(GameObject other) boolean
        +allCollisionsWith(GameScene scene, Class~T~ clazz) List~T~
        +tryDamage(GameScene scene, GameObject obj, float damage) boolean
        +getX() float
        +getY() float
        +getWidth() float
        +getHeight() float
        +hasCollisions() boolean
    }

    class Tank {
        -Player player
        -float angleRadians
        -float angleSpeedRadiansPerSecond
        -float throttle
        -boolean isShooting
        -float shootCooldown
        -float health
        +Tank(Player player, float x, float y)
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +setShooting(boolean shooting) void
        +tryShoot(GameScene scene) void
        +tryDamage(GameScene scene, GameObject obj, float damage) boolean
        +setThrottle(float throttle) void
        +setRotation(float angleRad) void
        +setRotationSpeed(float angleSpeedRadiansPerSecond) void
        +isAlive() boolean
        +getHealth() float
        +setHealth(float health) void
        +getPlayer() Player
    }

    class Bullet {
        -Player player
        -float angleRadians
        +Bullet(Player player, float xMiddle, float yMiddle, float angleRadians)
        +update(GameScene scene, float deltaSeconds) void
        -explode(GameScene scene) void
        +draw(Graphics2D g, Assets assets) void
        +getPlayer() Player
    }

    class Explosion {
        -float timeSeconds
        +Explosion(float xMiddle, float yMiddle)
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +hasCollisions() boolean
    }

    class Tile {
        -TileType type
        +Tile(TileType type, float x, float y)
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +hasCollisions() boolean
    }

    class TileType {
        <<enumeration>>
        Sand
        MetalCrate
        -String path
        -boolean collisions
        +all()$ TileType[]
        +getPath() String
        +hasCollisions() boolean
    }

    class Hearts {
        -Tank tank
        +Hearts(Tank tank)
        -getHealthbarX(Player player)$ int
        -getHealthbarWidth(Player player)$ int
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +hasCollisions() boolean
    }

    class HomeButton {
        -boolean hovered
        -boolean pressed
        +HomeButton(float x, float y, float size)
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        -drawHouse(Graphics2D g, int x, int y, int w, int h, Color doorColor) void
        +contains(int mouseX, int mouseY) boolean
        +setHovered(boolean hovered) void
        +setPressed(boolean pressed) void
        +isPressed() boolean
        +hasCollisions() boolean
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
        +getColorNameGerman() String
        +getIndex() int
    }

    class Input {
        <<interface>>
        +player() Player
        +applyInput(Tank tank) void
    }

    class KeyboardInput {
        -int FORWARD_INDEX$ = 0
        -int BACKWARD_INDEX$ = 1
        -int TURN_CLOCKWISE_INDEX$ = 2
        -int TURN_COUNTER_CLOCKWISE_INDEX$ = 3
        -int SHOOTING_INDEX$ = 4
        -int SECOND_SHOOTING_INDEX$ = 5
        -Player player
        -int[] keys
        -boolean[] keyStates
        +KeyboardInput(Player player, int forwardKey, int backwardKey, int turnClockwiseKey, int turnCounterClockwiseKey, int shootKey)
        +KeyboardInput(Player player, int forwardKey, int backwardKey, int turnClockwiseKey, int turnCounterClockwiseKey, int shootKey, int secondShootKey)
        +onKeyEvent(KeyEvent event, boolean isDown) void
        +applyInput(Tank tank) void
        +player() Player
    }

    GameObject <|-- Tank
    GameObject <|-- Bullet
    GameObject <|-- Explosion
    GameObject <|-- Tile
    GameObject <|-- Hearts
    GameObject <|-- HomeButton
    Input <|.. KeyboardInput

    GameScene "1" --> "*" GameObject : objects
    GameScene "1" --> "1" HomeButton : homeButton
    GameScene "1" --> "2" KeyboardInput : p1Input, p2Input

    Tank "*" --> "1" Player : player
    Bullet "*" --> "1" Player : player
    Tile "*" --> "1" TileType : type
    Hearts "1" --> "1" Tank : tank
    KeyboardInput "*" --> "1" Player : player

    Tank ..> Bullet : erzeugt
    Bullet ..> Explosion : erzeugt beim Einschlag
    Bullet ..> Tank : trifft
    Input ..> Tank : steuert
```

---

## Hinweise zum aktuellen Stand

- `KeyboardInput` ist eine **innere Klasse** von `Input` (`Input.KeyboardInput`), `TileType` ist ein **inneres Enum** von `Tile` (`Tile.TileType`).
- `GameScene` benutzt zusätzlich einen anonymen `MouseAdapter` für den Home-Knopf. Der ist im Diagramm nicht als eigene Klasse eingezeichnet.
- Die Spielwelt besteht aus `GameObject`s in einer Liste. Neue und gelöschte Objekte werden in `newObjects` / `removedObjects` gesammelt und erst am Ende eines Frames übernommen.
- Gezeichnet wird in der Reihenfolge der Liste: Boden und Kisten (`Tile`) → `HomeButton` → `Hearts` → `Tank` → später erzeugte `Bullet`s und `Explosion`s. Dadurch fahren die Panzer über den Home-Knopf.
- `Player` kennt schon vier Spieler (P1–P4), im Spiel werden aktuell aber nur **P1 (Schwarz)** und **P2 (Grün)** benutzt.
- Die Ordner `client/`, `server/` und `common/` enthalten momentan keinen Quellcode, deshalb gibt es dazu kein Diagramm.
