# Klassendiagramm – Übersicht

Vereinfachte Fassung von [Klassendiagramm-aktuell.md](Klassendiagramm-aktuell.md).
Hier stehen **nur die Klassennamen**, ohne Attribute und Methoden, damit man auf einen Blick sieht, welche Klassen es gibt und wie sie zusammenhängen.
Die Beziehungen entsprechen eins zu eins dem aktuellen Code. Alle Details stehen im ausführlichen Diagramm.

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

    class ClientApp

    class Scene
    <<abstract>> Scene

    class MainMenuScene

    class GameScene

    class WinScene

    class StartButton

    class Assets

    class Utils

    class Consts
    <<Konstanten>> Consts

    class JPanel
    <<Swing>> JPanel

    class JButton
    <<Swing>> JButton

    class KeyListener
    <<interface>> KeyListener

    class GameObject
    <<abstract>> GameObject

    class Tank

    class Bullet

    class Explosion

    class Tile

    class TileType
    <<enumeration>> TileType

    class Hearts

    class HomeButton

    class Player
    <<enumeration>> Player

    class Input
    <<interface>> Input

    class KeyboardInput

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

`Consts` (Konstanten wie Fenstergröße, Geschwindigkeiten und Leben) und `Utils` (Hilfsfunktionen) werden von fast allen Klassen benutzt und haben deshalb keine eigenen Pfeile.
