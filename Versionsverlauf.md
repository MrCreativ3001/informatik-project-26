# Versionsverlauf – Tiny Remote Tanks

Übersicht über die wichtigsten Versionen des Spiels aus der Git-Historie, als Grundlage für den Vortrag.

| | |
| --- | --- |
| **Zeitraum** | 26.10.2026 – 07.12.2026 (6 Wochen, meist montags im Unterricht) |
| **Commits** | 101 insgesamt, davon 86 echte Änderungen und 15 Merges |
| **Beteiligt** | MrCreativ3001 (42 Commits) und Jan Reichelt (44 Commits) |
| **Code heute** | 18 Java-Dateien, ca. 1 550 Zeilen |

---

## 1. Wachstum des Codes

Zeilen Java-Code im Client (ohne Tests) an den wichtigsten Stationen:

```mermaid
xychart-beta
    title "Zeilen Java-Code im Client"
    x-axis ["29.10.", "02.11.", "09.11.", "09.11.", "16.11.", "16.11.", "30.11.", "30.11.", "30.11.", "07.12.", "07.12."]
    y-axis "Zeilen" 0 --> 1600
    bar [169, 325, 475, 598, 785, 860, 920, 1010, 1162, 1276, 1549]
```

| Datum | Version | Java-Dateien | Zeilen |
| --- | --- | :---: | :---: |
| 29.10. | Erste Stunde – leere Klassen | 6 | 169 |
| 02.11. | Erstes Fenster, Panzer dreht sich | 9 | 325 |
| 09.11. | Erste Steuerung per Tastatur | 11 | 475 |
| 09.11. | Kugeln | 12 | 598 |
| 16.11. | Kollisionen mit Wänden | 13 | 785 |
| 16.11. | Kugeln treffen, zwei Spieler | 13 | 867 |
| 30.11. | Neues Menü | 13 | 920 |
| 30.11. | Herzen als Lebensanzeige | 13 | 1 010 |
| 30.11. | Gewinnerbildschirm | 15 | 1 162 |
| 07.12. | Wände im Spielfeld | 16 | 1 276 |
| 07.12. | Home-Knopf und Explosionen (heute) | 18 | 1 549 |

---

## 2. Die Versionen im Einzelnen

### Version 0 – Projekt-Setup (26.10.)

`0b00b8c` · `0f455f1` · `6df9617`

- Leeres Gradle-Projekt angelegt, aufgeteilt in **drei Teilprojekte**: `client`, `server` und `common`.
- Die Idee damals: Das Spiel läuft am PC, die Panzer werden später **übers Handy** gesteuert (daher der Name *Tiny **Remote** Tanks*).
- Assets (Panzer-Sprites von OpenGameArt) hinzugefügt, Projektplanung angefangen.

### Version 1 – Erste Stunde (29.10.)

`36f9530`

Es gibt schon die Klassen, aber noch fast keinen Inhalt. Der Panzer ist eine leere Klasse, das Menü hat einen normalen Java-Knopf, der noch nichts macht:

```java
public class Tank {

}
```

```java
public MainMenuScene(ClientApp app) {
    this.app = app;

    startLocalButton = new JButton("Lokal spielen");
    startLocalButton.addActionListener(this::onLokalSpielen);
    this.add(startLocalButton);
}

public void onLokalSpielen(ActionEvent e) {
    app.setScene(null);   // noch keine Spielszene vorhanden
}
```

### Version 2 – Ein Panzer bewegt sich (02.11.)

`72a4535` bilder zeichnen · `9e2c6bd` schwarzes fenster · `bf324e1` fliegender panzer · `8c2d243` rotierender panzer

Zum ersten Mal sieht man etwas: ein schwarzes Fenster, in dem ein Panzer gezeichnet wird. Erst „fliegt“ er einfach nach rechts aus dem Bild …

```java
@Override
public void update(GameScene scene, float deltaSeconds) {
    this.x += 1;
}
```

… dann dreht er sich im Kreis:

```java
@Override
public void update(GameScene scene, float deltaSeconds) {
    // this.x += 1;
    this.angleRad += Utils.PI / 100;
}

@Override
public void draw(Graphics2D g, Assets assets) {
    g.translate(x, y);
    g.rotate(this.angleRad);
    g.drawImage(assets.tankImages.get(player), 0, 0, 100, 100, null);
}
```

Hier entsteht auch schon die Grundidee, die es bis heute gibt: Alles im Spiel ist ein **`GameObject`** mit `update()` (Logik) und `draw()` (Zeichnen).

### Version 3 – Steuerung und Kugeln (09.11.)

`d8bf67a` first input working :) · `db8ca2c` bullet angefangen · `e9e830b` finalize bullet · `d5d293c` improved input code

Der Panzer lässt sich mit der Tastatur fahren. In der ersten Version waren die Tasten noch **fest eingebaut**:

```java
private void onKeyEvent(KeyEvent event, boolean isDown) {
    boolean forward = p1Input.forward();
    boolean backward = p1Input.backward();
    // ...
    if (event.getKeyCode() == KeyEvent.VK_W) {
        forward = isDown;
    }
    if (event.getKeyCode() == KeyEvent.VK_S) {
        backward = isDown;
    }
    // ...
}
```

Noch am selben Tag wurde das umgebaut: Jetzt bekommt jeder Spieler ein eigenes `KeyboardInput` mit seinen Tasten. So war es später sehr einfach, einen zweiten Spieler hinzuzufügen:

```java
private KeyboardInput p1Input = new KeyboardInput(Player.P1,
        KeyEvent.VK_W, KeyEvent.VK_S, KeyEvent.VK_D, KeyEvent.VK_A, KeyEvent.VK_SPACE);
```

Außerdem kann der Panzer jetzt **schießen**.

### Version 4 – Kollisionen und Treffer (12.–16.11.)

`fadab87` icon · `8c7b5c5` Fadenkreuz-Mauszeiger · `fbb4fe5` kollisionen · `64292d4` hintergrund · `9e6b2b2` Treffer · `7ddb7fb` zwei spieler

- Panzer können nicht mehr durch Wände fahren (`GameObject.move()` prüft Kollisionen).
- Sand-Hintergrund statt schwarzem Fenster.
- Kugeln treffen Panzer, **aber es gibt noch keine Leben**: Ein Treffer wird erkannt, aber nur in der Konsole ausgegeben.

```java
for (Tank tank : allCollisionsWith(scene, Tank.class)) {
    if (tank.getPlayer() == getPlayer()) {
        continue;   // man kann sich nicht selbst treffen
    }

    tank.damage(this);
    scene.removeObject(this);
}
```

```java
public void damage(Bullet bullet) {
    System.out.println("Spieler " + getPlayer() + " wurde getroffen");
    // TODO
}
```

- Ab `7ddb7fb` gibt es **zwei Spieler** an einer Tastatur.

### Version 5 – Umbau, neues Menü und Herzen (30.11.)

`6b726d9` projektstruktur geändert · `6f24d22` new menu screen · `4fb2e2d` button class · `bf3dee3` herzen und leben · `8739080` fix hearts

**Projektstruktur vereinfacht:** Die Fernsteuerung übers Handy war in der Zeit nicht zu schaffen. Deshalb wurden `server` und `common` entfernt, das Projekt ist jetzt ein einzelnes Gradle-Projekt (213 Dateien verschoben).

**Neues Menü:** Statt dem grauen Java-Knopf gibt es jetzt einen selbst gezeichneten Startbildschirm mit Titel, großem Panzer, Explosion und eigenem `StartButton`.

**Herzen:** Panzer haben Leben, die als Herzen angezeigt werden. In der ersten Version war noch ein Fehler drin. Die `if`-Abfrage war leer, deshalb wurden **immer volle Herzen** gezeichnet, egal wie viel Leben der Panzer hatte:

```java
if (isFull) {
} else if (isHalf) {

}
g.drawImage(assets.heartFull, (int) heartX, (int) healthbarY, (int) heartWidth, (int) heartWidth, null);
```

Heute ist das korrekt und die Herzen sind eine eigene Klasse `Hearts`:

```java
if (isFull) {
    g.drawImage(assets.heartFull, ...);
} else if (isHalf) {
    g.drawImage(assets.heartHalf, ...);
} else {
    g.drawImage(assets.heartEmpty, ...);
}
```

**Zweite Schuss-Taste für Mac** (`5fb0e87`): Auf dem Mac gibt es keine rechte Strg-Taste, deshalb kann Spieler 2 auch mit der rechten Option-Taste schießen.

### Version 6 – Gewinnerbildschirm (30.11.)

`fb2c61a` win screen angefangen · `17ad6ab` updated winscreen

Wer übrig bleibt, gewinnt. Zuerst war der Gewinnerbildschirm nur ein Text:

```java
String message = winner.getColorNameGerman() + " hat Gewonnen!";
g.drawString(message, titleX, 130);
```

Danach kamen Sand-Hintergrund, der Panzer des Gewinners und ein Knopf „ZUM MENÜ“ dazu.

### Version 7 – Feinschliff (04.–07.12.)

`02d772d` README · `a405d2f` herzen gefixed · `18bfd0c` wände und bullet fix · `75a9968` home button · `0b58992` explosionen · `e28fcf5` app icon

- Ausführliche README mit Screenshots und Steuerung, Tastenbelegung auch im Hauptmenü.
- Metallkisten als Hindernisse in der Mitte des Spielfelds. Kugeln schlagen dort ein.
- Home-Knopf im Spiel, um zurück ins Menü zu kommen. Die Panzer können darüber fahren.
- Kleine Explosion bei jedem Einschlag einer Kugel.
- Der Panzer aus dem Menü ist jetzt auch das App-Icon (auch im Mac-Dock).

---

## 3. Commit-Verlauf (geglättet)

Alle 86 Commits in zeitlicher Reihenfolge, **ohne die Merge-Commits**. Die Merges entstehen nur, weil wir beide gleichzeitig am Projekt gearbeitet haben, und enthalten keine eigenen Änderungen.
Hervorgehobene Commits mit Beschriftung sind die Stationen aus Abschnitt 2. **(M)** = MrCreativ3001, **(J)** = Jan Reichelt.

```mermaid
%%{init: {"gitGraph": {"mainBranchName": "master", "showBranches": false}} }%%
gitGraph TB:
    commit id: "26.10. 0b00b8c first commit (M)" type: HIGHLIGHT tag: "Start"
    commit id: "26.10. e8402ff Update README.md (J)"
    commit id: "26.10. 0f455f1 gradle init (M)"
    commit id: "26.10. 6df9617 gradle multiprojekt mit client,server,common configuriert (M)"
    commit id: "27.10. 948653c Add assets section to README (M)"
    commit id: "29.10. c6e2c7a update gradle (M)"
    commit id: "29.10. 55959b2 projektplanungsdatei hinzugefügt (J)"
    commit id: "29.10. a265457 Updated Projektplanung (J)"
    commit id: "29.10. 7fd2e3a add assets (M)"
    commit id: "29.10. 518d446 Client Projektplanung hinzugefügt (M)"
    commit id: "29.10. 71feee4 found a name (J)"
    commit id: "29.10. bf358e1 updated übersicht as well as assets (J)"
    commit id: "29.10. 40d3a4d hinzugefügt projektplanung und json pakete (M)"
    commit id: "29.10. e71a923 better sorted assets list (J)"
    commit id: "29.10. 36f9530 erste stunde (M)" type: HIGHLIGHT tag: "Erste Stunde"
    commit id: "02.11. 7e6753f renamed folder (M)"
    commit id: "02.11. 6255eb0 fix client error (M)"
    commit id: "02.11. 963da65 änderung (M)"
    commit id: "02.11. 72a4535 bilder zeichnen (M)"
    commit id: "02.11. c26b98e added more points to Dokumentationt (J)"
    commit id: "02.11. a5d37fc Ignored temporary files from MacOS (J)"
    commit id: "02.11. 7b78def scenen (M)"
    commit id: "02.11. 0960e49 fenster größe (M)"
    commit id: "02.11. 82465d2 make gradlew executable (J)"
    commit id: "02.11. a8a607d add line config (M)"
    commit id: "02.11. 9e2c6bd schwarzes fenster (M)" type: HIGHLIGHT tag: "Erstes Fenster"
    commit id: "02.11. bf324e1 fliegender panzer (M)"
    commit id: "02.11. 8c2d243 rotierender panzer (M)" type: HIGHLIGHT tag: "Panzer dreht sich"
    commit id: "02.11. 20cff82 eingaben starten (M)"
    commit id: "09.11. b52e4bf renormalized line endings (M)"
    commit id: "09.11. 197608a Aktualisierung der Projektdoku (J)"
    commit id: "09.11. d5db9d2 Aktualisierung der Projektdoku (J)"
    commit id: "09.11. 7c91306 Compilerfehler behoben, alte AppTests entfernt (J)"
    commit id: "09.11. d8bf67a first input working  -) (M)" type: HIGHLIGHT tag: "Erste Steuerung"
    commit id: "09.11. bcc728b mermaid test (M)"
    commit id: "09.11. 9ecc2b5 added class diagramms (J)"
    commit id: "09.11. 0409a25 updated abgeschlossene aufgaben (J)"
    commit id: "09.11. d55d5ba updated abgeschlossene aufgaben (J)"
    commit id: "09.11. 9e353be updated Abgeschlossene Aufgaben (J)"
    commit id: "09.11. ce00704 updated Abgeschlossene Aufgaben (J)"
    commit id: "09.11. 7d7172a Igrnore VS-Code Workspaces (J)"
    commit id: "09.11. af75e54 Ignore VS-Code Workspaces (J)"
    commit id: "09.11. db8ca2c bullet angefangen (M)"
    commit id: "09.11. 16962bb java extension null analysis (M)"
    commit id: "09.11. 555cb28 fix tank movement (M)"
    commit id: "09.11. e9e830b finalize bullet (M)" type: HIGHLIGHT tag: "Kugeln"
    commit id: "09.11. d5d293c improved input code, to make using different keybindings easier (M)"
    commit id: "12.11. fadab87 added icon (M)"
    commit id: "12.11. 8c7b5c5 added cooler mouse cursor (M)"
    commit id: "16.11. e2207ee Update projektplanung (J)"
    commit id: "16.11. e222837 Fix bullet spawn (J)"
    commit id: "16.11. 24244c1 added healthbar icons (J)"
    commit id: "16.11. f04bcf4 bullet spawn area change (J)"
    commit id: "16.11. 798b231 fixed warnings (J)"
    commit id: "16.11. bfb3d26 updated projektplanung (J)"
    commit id: "16.11. 341e112 renamed healthbar icons (J)"
    commit id: "16.11. 37937a2 updated projektplanung (J)"
    commit id: "16.11. fbb4fe5 kollisionen hinzugefügt (M)" type: HIGHLIGHT tag: "Kollisionen"
    commit id: "16.11. d8c577c projectplanung - kollisionen (M)"
    commit id: "16.11. 64292d4 hintergrund (M)"
    commit id: "16.11. af38b82 fixed markdownlint warnings (J)"
    commit id: "16.11. 016d00b fixed markdownlint warnings (J)"
    commit id: "16.11. 9e6b2b2 kugeln können den panzer nun treffen, aber es gibt noch keine leben (M)" type: HIGHLIGHT tag: "Treffer"
    commit id: "16.11. a23f06f deleted mermaid diagramm (J)"
    commit id: "16.11. 7ddb7fb zwei spieler (M)" type: HIGHLIGHT tag: "Zwei Spieler"
    commit id: "30.11. 6b726d9 projektstruktur geändert (M)" type: HIGHLIGHT tag: "Neue Struktur"
    commit id: "30.11. 6f24d22 new menu screen (J)" type: HIGHLIGHT tag: "Neues Menü"
    commit id: "30.11. 700c144 drawed button (J)"
    commit id: "30.11. 4fb2e2d button class (J)"
    commit id: "30.11. bf3dee3 herzen und leben (M)" type: HIGHLIGHT tag: "Herzen"
    commit id: "30.11. 8739080 fix hearts (M)"
    commit id: "30.11. 5fb0e87 added mac second player keybind (J)"
    commit id: "30.11. fb2c61a win screen angefangen (M)" type: HIGHLIGHT tag: "Gewinnerbildschirm"
    commit id: "30.11. 17ad6ab updated winscreen (J)"
    commit id: "04.12. 02d772d much more detailed readme (J)"
    commit id: "04.12. b8780d3 updated readme (J)"
    commit id: "07.12. 6806b3f leben verbessert (M)"
    commit id: "07.12. a486732 added control information and updated readme screenshot (J)"
    commit id: "07.12. a405d2f herzen gefixed (M)"
    commit id: "07.12. 18bfd0c wände und bullet fix (M)" type: HIGHLIGHT tag: "Wände"
    commit id: "07.12. a5f745d updates screenshots for newest game version (J)"
    commit id: "07.12. 75a9968 added home button to main game (J)" type: HIGHLIGHT tag: "Home-Knopf"
    commit id: "07.12. 0b58992 added explosion animation with exsisting assets (J)" type: HIGHLIGHT tag: "Explosionen"
    commit id: "07.12. 4489b65 updated readme with new screenshot (J)"
    commit id: "07.12. e28fcf5 updated app icon (J)"
    commit id: "07.12. 6d73d34 added new class diagramm (J)" type: HIGHLIGHT tag: "Heute"
```

---

## 4. Alte Versionen selbst ausprobieren

Jede Version lässt sich über ihren Commit-Hash wieder herstellen:

```bash
# alte Version auschecken (z. B. "rotierender Panzer")
git switch --detach 8c2d243

# starten – bis zum 16.11. war es noch ein Multi-Projekt:
./gradlew :client:run
# ab dem 30.11. (Commit 6b726d9):
./gradlew run

# zurück zur aktuellen Version
git switch master
```

> Hinweis: Neben `master` gibt es noch einen Branch `main` mit einem einzelnen, unabhängigen Commit (`7560ecf`, „Initiales Projekt-Setup“). Er gehört nicht zum eigentlichen Verlauf und ist im Diagramm nicht enthalten.
