package de.informatik.project.client;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class GameScene extends Scene {

    private final ClientApp app;

    public GameScene(ClientApp app) {
        this.app = app;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.clearRect(0, 0, 1000, 1000);

        BufferedImage image = app.getAssets().image;
        g.drawImage(image, 0, 0, 1000, 1000, null);
    }

    @Override
    public void destroy() {
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(1000, 1000);
    }

}
