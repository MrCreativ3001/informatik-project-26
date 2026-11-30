package de.informatik.project.client;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;

import javax.swing.JButton;

public class MainMenuScene extends Scene {

    private final ClientApp app;

    private final Dimension size = new Dimension(1280, 720);

    public MainMenuScene(ClientApp app) {
        this.app = app;

        // Kein Layout-Manager -> wir legen die Position vom Knopf selbst fest
        this.setLayout(null);

        JButton startButton = new JButton("Start");
        startButton.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 28));
        startButton.setBounds(520, 560, 240, 70); // x, y, Breite, Höhe
        startButton.addActionListener(this::onStart);
        this.add(startButton);
    }

    public void onStart(ActionEvent e) {
        Utils.logInfo("Start gedrückt");

        GameScene scene = new GameScene(app);
        app.setScene(scene);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;
        Assets assets = app.getAssets();

        // Hintergrund: Sand-Kacheln
        for (int x = 0; x < size.width; x += Consts.TILE_SIZE) {
            for (int y = 0; y < size.height; y += Consts.TILE_SIZE) {
                g.drawImage(assets.sand, x, y, Consts.TILE_SIZE, Consts.TILE_SIZE, null);
            }
        }

        // Überschrift: erst ein grauer Schatten, dann der weiße Text leicht versetzt darüber
        String title = "Tiny Remote Tanks";
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 72));
        int titleX = (size.width - g.getFontMetrics().stringWidth(title)) / 2; // zentriert
        g.setColor(new Color(0, 0, 0, 120));
        g.drawString(title, titleX + 4, 134);
        g.setColor(Color.WHITE);
        g.drawString(title, titleX, 130);

        // Panzer: Im Bild zeigen die Rohre nach unten.
        // Wir drehen um -90° (um die Mitte vom Panzer), damit sie nach rechts zeigen,
        // zeichnen den Panzer und drehen danach wieder zurück.
        g.rotate(-Math.PI / 2, 560, 350);
        g.drawImage(assets.icon, 467, 236, 186, 228, null);
        g.rotate(Math.PI / 2, 560, 350);

        // Explosion direkt vor den Rohren
        g.drawImage(assets.explosion, 664, 250, 200, 200, null);
    }

    @Override
    public void destroy() {
    }

    @Override
    public Dimension getPreferredSize() {
        return this.size;
    }

}
