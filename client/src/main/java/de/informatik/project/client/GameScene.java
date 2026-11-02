package de.informatik.project.client;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

import de.informatik.project.client.game.GameObject;
import de.informatik.project.client.game.Player;
import de.informatik.project.client.game.Tank;

public class GameScene extends Scene {

    private final ClientApp app;

    private final Dimension size = new Dimension(1280, 720);
    private final List<GameObject> objects = new ArrayList<>();

    public GameScene(ClientApp app) {
        this.app = app;

        this.setup();
    }

    private void setup() {
        this.objects.add(new Tank(Player.P1));
    }

    private void update(float deltaSeconds) {
        this.objects.forEach(obj -> obj.update(this, deltaSeconds));
    }

    private void draw(Graphics2D g) {
        this.objects.forEach(obj -> {
            Graphics2D objectGraphics = (Graphics2D) g.create();
            obj.draw(objectGraphics, this.app.getAssets());
            objectGraphics.dispose();
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        this.update(1.0f / 60f);

        // Hintergrund löschen
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, (int) this.size.getWidth(), (int) this.size.getHeight());

        // Zeichnen
        this.draw((Graphics2D) g);

        // Repaint anfordern
        this.repaint();
    }

    public void addObject(GameObject object) {
        this.objects.add(object);
    }

    @Override
    public void destroy() {
    }

    @Override
    public Dimension getPreferredSize() {
        return this.size;
    }

}
