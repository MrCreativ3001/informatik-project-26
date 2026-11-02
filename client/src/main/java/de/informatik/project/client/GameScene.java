package de.informatik.project.client;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

import de.informatik.project.client.game.GameObject;

public class GameScene extends Scene {

    private final ClientApp app;

    private final Dimension size = new Dimension(1280, 720);
    private final List<GameObject> objects = new ArrayList<>();

    public GameScene(ClientApp app) {
        this.app = app;

        this.setup();
    }

    private void setup() {
        this.objects.clear();
    }

    public void addObject(GameObject object) {
        this.objects.add(object);
    }

    private void update(float deltaSeconds) {
        this.objects.forEach(obj -> obj.update(this, deltaSeconds));
    }

    private void draw(Graphics g) {
        this.objects.forEach(obj -> obj.draw(g, this.app.getAssets()));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        this.update(1.0f / 60f);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, (int) this.size.getWidth(), (int) this.size.getHeight());
        this.draw(g);

        this.repaint();
    }

    @Override
    public void destroy() {
    }

    @Override
    public Dimension getPreferredSize() {
        return this.size;
    }

}
