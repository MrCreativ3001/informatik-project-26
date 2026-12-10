# Klassendiagramm – Übersicht (ohne Attribute)

Vereinfachte Fassung von [Klassendiagramm-aktuell.md](Klassendiagramm-aktuell.md).
Die **Attribute sind weggelassen**, damit man besser sieht, welche Klassen es gibt, was sie können und wie sie zusammenhängen.
Methoden und Beziehungen entsprechen eins zu eins dem aktuellen Code.

**Legende:** `+` public · `-` private · `#` protected · `$` static · `*` abstract
**Pfeile:** `<|--` erbt von · `<|..` implementiert · `-->` hat ein / kennt · `..>` benutzt / erzeugt

## Auf einen Blick

- **`ClientApp`** startet das Spiel, hält das Fenster und wechselt zwischen den Szenen.
- **Szenen:** `MainMenuScene` (Startbildschirm) → `GameScene` (das eigentliche Spiel) → `WinScene` (Gewinner). Über den Home-Knopf oder „ZUM MENÜ“ geht es zurück ins Menü.
- **Spielobjekte:** Alles im Spiel ist ein `GameObject` mit `update()` (Logik) und `draw()` (Zeichnen): Panzer, Kugeln, Explosionen, Kacheln, Herzen und der Home-Knopf.
- **Ablauf beim Schießen:** `Tank` erzeugt eine `Bullet` → die Kugel trifft einen `Tank` oder eine Wand → an der Stelle entsteht eine `Explosion`.
- **Steuerung:** `KeyboardInput` liest die Tasten und steuert damit den `Tank`.

## Diagramm

```mermaid
classDiagram
    direction TB

    class ClientApp {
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
        +MainMenuScene(ClientApp app)
        +onStart(ActionEvent e) void
        #paintComponent(Graphics graphics) void
        -drawControls(Graphics2D g, int x, int y, int width, int height) void
        -drawCentered(Graphics2D g, String text, int centerX, int y) void
        -drawShadowed(Graphics2D g, String text, int x, int y) void
        +destroy() void
    }

    class GameScene {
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
        +WinScene(ClientApp app, Player winner)
        +onMenu(ActionEvent e) void
        #paintComponent(Graphics graphics) void
        +destroy() void
    }

    class StartButton {
        +StartButton(String text, Image bullet, Image explosion)
        #paintComponent(Graphics graphics) void
    }

    class Assets {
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
        <<Konstanten>>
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

    class GameObject {
        <<abstract>>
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
        +Bullet(Player player, float xMiddle, float yMiddle, float angleRadians)
        +update(GameScene scene, float deltaSeconds) void
        -explode(GameScene scene) void
        +draw(Graphics2D g, Assets assets) void
        +getPlayer() Player
    }

    class Explosion {
        +Explosion(float xMiddle, float yMiddle)
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +hasCollisions() boolean
    }

    class Tile {
        +Tile(TileType type, float x, float y)
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +hasCollisions() boolean
    }

    class TileType {
        <<enumeration>>
        Sand
        MetalCrate
        +all()$ TileType[]
        +getPath() String
        +hasCollisions() boolean
    }

    class Hearts {
        +Hearts(Tank tank)
        -getHealthbarX(Player player)$ int
        -getHealthbarWidth(Player player)$ int
        +update(GameScene scene, float deltaSeconds) void
        +draw(Graphics2D g, Assets assets) void
        +hasCollisions() boolean
    }

    class HomeButton {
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
        +KeyboardInput(Player player, int forwardKey, int backwardKey, int turnClockwiseKey, int turnCounterClockwiseKey, int shootKey)
        +KeyboardInput(Player player, int forwardKey, int backwardKey, int turnClockwiseKey, int turnCounterClockwiseKey, int shootKey, int secondShootKey)
        +onKeyEvent(KeyEvent event, boolean isDown) void
        +applyInput(Tank tank) void
        +player() Player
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

`Consts` enthält nur Konstanten (Fenstergröße, Geschwindigkeiten, Leben, …) und hat deshalb in dieser Übersicht keinen Inhalt. Die Werte stehen in [Klassendiagramm-aktuell.md](Klassendiagramm-aktuell.md).
