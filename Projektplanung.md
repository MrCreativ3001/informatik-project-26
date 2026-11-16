# Projektplanung

Mitglieder:

- Tim
- Henry
- Jan

## Vorgehensweise

1. Einrichten der Programierumgebung (Vscode & Github)
2. Einrichten von Gradle
3. Ideenfindung
    1. Hauptidee kleines Multiplayer Game
    2. Clientside Spiel
    3. Serverside Eingabe für die Spieler
    4. Namensfindung
        - Tiny Remote Tanks
4. Aufgabenfindung
    1. Dokumentation
        - Einfügen vom Grafikobjekt ins JPanel
        - Einfügen und bewegen von Bildern im Grafikobjekt
    2. Planung für Client und Server verbindung
        - Beide Kommunizieren mit Json
        - Siehe [JSON Pakete](./jsonPakete.md)
    3. Entwicklung Client
        1. Fenster Öffnen
        2. Assets ins Programm laden
            - Quelle für zeichnen: <https://docs.oracle.com/javase/tutorial/uiswing/painting/index.html>
        3. Hauptbildschirm
        4. Lokaler Spielmodus machen
            - Panzer mit: Positionen, Schusscooldown
        5. Mit Multispieler verbinden
    4. Entwicklung Server
        1. Server
            - Websockets für Verbindung
        2. Webseite
            - Ein Joysticks, Zwei Knöpfe
    5. Testing
    6. Kommentare
    7. Deployment
5.

## Abgeschlossene Aufgaben

- 2.11.26
    - Rotierender Panzer
        - Tim
        - Jan
    - Allgemeine Übersicht über unser Projekt
        - Henry
    - Erste Beispiele für die Lehrkrafts

- 09.11.26
    - Erste Tastensteuerung für die Panzer
        - Tim
    - Projekt Doku
        - Jan
    - Klassendiagramme
        - Henry
        - Jan
        - Erstellt mir KI mir unseren Handgeschriebenen vorlagen.

            ```text
            "Wir müssen nach diesem Beispiel klassendiagramne erstellen. Nimm alle Schon vorhandennen klassen und mache eine übersicht als ersten scatch sozusagen. Am ende soll das game ja so sein das man per Tastatur die Kleinen panzer auf der karte steuern kann, man leben hat die man abschießen kann, ein leaderboard und eventuell ein paar kleine booster für die panzer die man einsammeln kann. Lege dafür das Dokument "Kassendiagramm.md" an und nutze Markdown mit dem Klassendiagramm feature von Mermade um diese zu erstellen
            ```

- 12.11.26
    - Implementation Curser
        - Tim
    Implementation Bullet
        - Tim
- 16.11.26
    - Grafische Fixes Bullet
        - Jan
        - KI-Prompt

        ```text
        Wir haben aktuell das problem das die geschossene kugel, wenn der panzer nach links oder nach rechts zeigt nicht mittig in der textur erscheint, nach oben und unten jedoch schon. Kannst du einmal suchen woran das liegt
        ```

    - Kollisionen
        - Tim
        - Wände (als Tile) hinzugefügt (Bilder laden, zeichnen)
        - gucken ob panzer der Panzer beim bewegen sich in eine Wand bewegt -> ihn zurückbewegen
    - Hintergrund
        - Sand als Tile hinzugefügt
        - Am start wird der Hintergrund generiert
    - Kugel Kollisionen
        - Kugeln erkennen nun, wenn sie einen Panzer getroffen haben
    - Zweiten Spieler hinzugefügt
        - Neuer Panzer
        - Eingaben für Sp2
