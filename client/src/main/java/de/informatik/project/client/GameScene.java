package de.informatik.project.client;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

import de.informatik.project.client.game.GameObject;
import de.informatik.project.client.game.Input;
import de.informatik.project.client.game.Input.KeyboardInput;
import de.informatik.project.client.game.Player;
import de.informatik.project.client.game.Tank;

public class GameScene extends Scene implements KeyListener {

    private final ClientApp app;

    private final Dimension size = new Dimension(1280, 720);

    private final List<GameObject> objects = new ArrayList<>();
    /// Objekte, die am Ende von dem jetzigen Frame hinzugefügt werden
    /// -> Man darf Listen nicht verändern, während man durch sie durch geht
    private final List<GameObject> newObjects = new ArrayList<>();

    public GameScene(ClientApp app) {
        this.app = app;

        this.setup();

        this.addKeyListener(this);
    }

    private void setup() {
        addObject(new Tank(Player.P1));
        this.lastUpdateMillis = Utils.getTimeMillis();
    }

    private void updateObjects(float deltaSeconds) {
        objects.forEach(obj -> obj.update(this, deltaSeconds));

        objects.addAll(newObjects);
        newObjects.clear();
    }

    public void addObject(GameObject object) {
        this.newObjects.add(object);
    }

    private void drawObjects(Graphics2D g) {
        this.objects.forEach(obj -> {
            Graphics2D objectGraphics = (Graphics2D) g.create();
            obj.draw(objectGraphics, this.app.getAssets());
            objectGraphics.dispose();
        });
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
        g.fillRect(0, 0, (int) this.size.getWidth(), (int) this.size.getHeight());

        // Zeichnen
        this.drawObjects((Graphics2D) g);

        // Repaint anfordern
        this.repaint();
    }

    private KeyboardInput p1Input = new KeyboardInput(Player.P1, false, false, false,
            false, false);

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
        boolean forward = p1Input.forward();
        boolean backward = p1Input.backward();
        boolean turnClockwise = p1Input.turnClockwise();
        boolean turnCounterClockwise = p1Input.turnCounterClockwise();
        boolean shooting = p1Input.shooting();

        if (event.getKeyCode() == KeyEvent.VK_W) {
            forward = isDown;
        }
        if (event.getKeyCode() == KeyEvent.VK_S) {
            backward = isDown;
        }
        if (event.getKeyCode() == KeyEvent.VK_D) {
            turnClockwise = isDown;
        }
        if (event.getKeyCode() == KeyEvent.VK_A) {
            turnCounterClockwise = isDown;
        }
        if (event.getKeyCode() == KeyEvent.VK_SPACE) {
            shooting = isDown;
        }

        p1Input = new KeyboardInput(
                Player.P1,
                forward,
                backward,
                turnClockwise,
                turnCounterClockwise,
                shooting);

        Utils.logDebug(p1Input.toString());

        this.applyInput(p1Input);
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

    @Override
    public Dimension getPreferredSize() {
        return this.size;
    }

}
