# Tiny Remote Tanks

**Informatikprojekt 26** – ein kleines, chaotisches Panzer-Multiplayerspiel in Java

![Java](https://img.shields.io/badge/Java-Swing-orange?logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle&logoColor=white)
![Spieler](https://img.shields.io/badge/Spieler-2-2ecc71)

![Hauptmenü](docs/screenshots/hauptmenu.png)

---

## Übersicht

Die grundliegende Idee war ein, für unsere Halbjahresleistung im Informatikunterricht, simples und lustiges Multiplayergame zu erstellen. Basis hierfür ist Java um den Hauptteil des Spieles umzusetzten. Die "Remotes" werden dann über einen kleinen Webserver realisiert.

## Screenshots

| Im Spiel | Gewinner |
| :---: | :---: |
| ![Zwei Panzer im Gefecht](docs/screenshots/spiel.png) | ![Gewinnerbildschirm](docs/screenshots/gewinner.png) |
| Zwei Panzer, Kugeln und Lebensanzeige | Der letzte Panzer gewinnt die Runde |

## Steuerung

| Aktion | Spieler 1 (Schwarz) | Spieler 2 (Grün) |
| --- | :---: | :---: |
| Vorwärts | `W` | `↑` |
| Rückwärts | `S` | `↓` |
| Nach links drehen | `A` | `←` |
| Nach rechts drehen | `D` | `→` |
| Schießen | `Leertaste` | `Strg` / rechte `Option` (Mac) |

Jeder Panzer hat **2 Herzen** (4 Treffer). Wer zuletzt noch fährt, gewinnt.

## Starten

Voraussetzung ist ein aktuelles JDK. Gradle muss nicht installiert sein, der Wrapper liegt im Repo.

```bash
# macOS / Linux
./gradlew run

# Windows
gradlew.bat run
```

## Projektstruktur

```text
src/main/java/de/informatik/project/client/
├── ClientApp.java        # Einstiegspunkt, Fenster & Szenenwechsel
├── MainMenuScene.java    # Hauptmenü
├── GameScene.java        # Spiellogik & Eingabe
├── WinScene.java         # Gewinnerbildschirm
└── game/                 # Panzer, Kugeln, Kacheln, Input
src/main/resources/       # Sprites (Panzer, Kugeln, Explosionen, Herzen, …)
```

## Dokumentation

- [Projektplanung](Projektplanung.md)
- [Klassendiagramm](Klassendiagramm.md)
- [JSON Pakete](jsonPakete.md) – Kommunikation zwischen Client und Server

---

## Assets

- Topdown Tank Assets
  - [Opengameart](https://opengameart.org/content/top-down-tanks-redux)
