package de.informatik.project.client;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import de.informatik.project.client.game.GameObject;
import de.informatik.project.client.game.Hearts;
import de.informatik.project.client.game.HomeButton;
import de.informatik.project.client.game.Input;
import de.informatik.project.client.game.Input.KeyboardInput;
import de.informatik.project.client.game.Player;
import de.informatik.project.client.game.Tank;
import de.informatik.project.client.game.Tile;
import de.informatik.project.client.game.Tile.TileType;

public class GameScene extends Scene implements KeyListener {

    private final ClientApp app;

    private final List<GameObject> objects = new ArrayList<>();
    /// Objekte, die am Ende von dem jetzigen Frame hinzugefügt werden
    /// -> Man darf Listen nicht verändern, während man durch sie durch geht
    private final List<GameObject> newObjects = new ArrayList<>();
    private final List<GameObject> removedObjects = new ArrayList<>();

    private final HomeButton homeButton = new HomeButton(20, 20, 64);

    public GameScene(ClientApp app) {
        this.app = app;

        this.setup();

        this.addKeyListener(this);

        // Maus für den Home-Knopf
        MouseAdapter mouse = new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                onMouseMoved(e);
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                onMouseMoved(e);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                homeButton.setPressed(homeButton.contains(e.getX(), e.getY()));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                boolean clicked = homeButton.isPressed() && homeButton.contains(e.getX(), e.getY());
                homeButton.setPressed(false);
                if (clicked) {
                    onHome();
                }
            }
        };
        this.addMouseListener(mouse);
        this.addMouseMotionListener(mouse);
    }

    private void onMouseMoved(MouseEvent e) {
        boolean hovered = homeButton.contains(e.getX(), e.getY());
        homeButton.setHovered(hovered);
        this.setCursor(new Cursor(hovered ? Cursor.HAND_CURSOR : Cursor.CROSSHAIR_CURSOR));
    }

    private void onHome() {
        Utils.logInfo("Home gedrückt");

        app.setScene(new MainMenuScene(app));
    }

    private void setup() {
        // Boden:
        // - Wichtig: vor den Panzer hinzufügen, damit sie davor gezeichnet werden
        int tilesX = (Consts.WINDOW_WIDTH / Consts.TILE_SIZE) + 1;
        int tilesY = (Consts.WINDOW_HEIGHT / Consts.TILE_SIZE) + 1;
        for (int x = 0; x < tilesX; x++) {
            for (int y = 0; y < tilesY; y++) {
                addTile(TileType.Sand, x, y);
            }
        }

        // Wände
        addTile(TileType.MetalCrate, 5, 2);
        addTile(TileType.MetalCrate, 5, 3);
        addTile(TileType.MetalCrate, 5, 4);
        addTile(TileType.MetalCrate, 6, 2);
        addTile(TileType.MetalCrate, 6, 3);
        addTile(TileType.MetalCrate, 6, 4);

        // Home-Knopf: nach dem Boden, aber vor den Panzern -> Panzer fahren darüber
        addObject(homeButton);

        // Panzer erstellen
        Tank t1 = new Tank(Player.P1,
                100 + Consts.TANK_WIDTH,
                100 + Consts.TANK_HEIGHT);
        Tank t2 = new Tank(Player.P2,
                Consts.WINDOW_WIDTH - (Consts.TANK_WIDTH * 2) - 100,
                Consts.WINDOW_HEIGHT - (Consts.TANK_HEIGHT * 2) - 100);

        t1.setRotation(0);
        t2.setRotation((float) (Math.PI));

        // Herzen hinzufügen
        addObject(new Hearts(t1));
        addObject(new Hearts(t2));

        // Panzer hinzufügen
        addObject(t1);
        addObject(t2);

        this.lastUpdateMillis = Utils.getTimeMillis();
    }

    private void addTile(TileType type, int x, int y) {
        addObject(new Tile(type, x * Consts.TILE_SIZE, y * Consts.TILE_SIZE));
    }

    private void updateObjects(float deltaSeconds) {
        objects.forEach(obj -> obj.update(this, deltaSeconds));

        objects.addAll(newObjects);
        newObjects.clear();
        objects.removeAll(removedObjects);
        removedObjects.clear();
    }

    public void addObject(GameObject object) {
        this.newObjects.add(object);
    }

    public void removeObject(GameObject object) {
        this.removedObjects.add(object);
    }

    public Iterable<GameObject> objects() {
        return this.objects;
    }

    private void drawObjects(Graphics2D g) {
        this.objects.forEach(obj -> {
            Graphics2D objectGraphics = (Graphics2D) g.create();
            obj.draw(objectGraphics, this.app.getAssets());
            objectGraphics.dispose();
        });
    }

    public void onPlayerDied(Tank _tank) {
        // Gucken ob und welcher Spieler noch am Leben ist
        int alivePlayers = 0;
        Tank winner = null;

        for (GameObject obj : this.objects) {
            if (obj instanceof Tank tank) {
                if (!tank.isAlive()) {
                    continue;
                }

                alivePlayers += 1;
                winner = tank;
            }
        }
        if (alivePlayers > 1) {
            winner = null;
        } else if (alivePlayers <= 0) {
            Utils.logInfo("Kein Spieler mehr am Leben, dies sollte nicht passieren");
            throw new IllegalStateException();
        }

        // Falls es nur einen Gewinner gibt, zur Gewinnscene übergehen
        if (winner != null) {
            this.app.setScene(new WinScene(this.app, winner.getPlayer()));
        }
    }

    private long lastUpdateMillis = 0;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        long deltaMillis = Utils.getTimeMillis() - this.lastUpdateMillis;
        float deltaSeconds = deltaMillis / 1000.0f;
        this.updateObjects(deltaSeconds);
        this.lastUpdateMillis += deltaMillis;

        // Hintergrund löschen
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, (int) Consts.WINDOW_WIDTH, (int) Consts.WINDOW_HEIGHT);

        // Zeichnen
        this.drawObjects((Graphics2D) g);

        // Repaint anfordern
        this.repaint();
    }

    private KeyboardInput p1Input = new KeyboardInput(Player.P1, KeyEvent.VK_W, KeyEvent.VK_S, KeyEvent.VK_D,
            KeyEvent.VK_A, KeyEvent.VK_SPACE);

    private KeyboardInput p2Input = new KeyboardInput(Player.P2, KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_RIGHT,
            KeyEvent.VK_LEFT, KeyEvent.VK_CONTROL, KeyEvent.VK_ALT);

    public void keyPressed(KeyEvent event) {
        this.onKeyEvent(event, true);
    }

    public void keyReleased(KeyEvent event) {
        this.onKeyEvent(event, false);
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Empty
    }

    private void onKeyEvent(KeyEvent event, boolean isDown) {
        // Nur die rechte Option-Taste soll zählen, die linke wird ignoriert
        if (event.getKeyCode() == KeyEvent.VK_ALT && event.getKeyLocation() == KeyEvent.KEY_LOCATION_LEFT) {
            return;
        }

        p1Input.onKeyEvent(event, isDown);
        this.applyInput(p1Input);

        p2Input.onKeyEvent(event, isDown);
        this.applyInput(p2Input);
    }

    private void applyInput(Input input) {
        objects.forEach(obj -> {
            if (obj instanceof Tank tank) {
                if (tank.getPlayer() == input.player()) {
                    input.applyInput(tank);
                }
            }
        });
    }

    @Override
    public void destroy() {
    }
}
