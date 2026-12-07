package de.informatik.project.client;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;

import de.informatik.project.client.game.Player;

public class MainMenuScene extends Scene {

    private final ClientApp app;

    public MainMenuScene(ClientApp app) {
        this.app = app;

        // knopf position
        this.setLayout(null);

        Assets assets = app.getAssets();
        StartButton startButton = new StartButton("FIRE", assets.bulletImages.get(Player.P4), assets.explosion);
        startButton.setBounds(500, 550, 280, 80); // x, y, Breite, Höhe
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
        for (int x = 0; x < Consts.WINDOW_WIDTH; x += Consts.TILE_SIZE) {
            for (int y = 0; y < Consts.WINDOW_HEIGHT; y += Consts.TILE_SIZE) {
                g.drawImage(assets.sand, x, y, Consts.TILE_SIZE, Consts.TILE_SIZE, null);
            }
        }

        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 72));
        drawCentered(g, "Tiny Remote Tanks", Consts.WINDOW_WIDTH / 2, 130);

        // Panzer mit Explosion (links)
        g.rotate(-Math.PI / 2, 290, 350);
        g.drawImage(assets.icon, 197, 236, 186, 228, null);
        g.rotate(Math.PI / 2, 290, 350);
        g.drawImage(assets.explosion, 394, 250, 200, 200, null);

        // Steuerung (rechts)
        drawControls(g, 680, 185, 530, 335);
    }

    private static final String[][] CONTROLS = {
            { "Vorwärts", "W", "\u2191" },
            { "Rückwärts", "S", "\u2193" },
            { "Links drehen", "A", "\u2190" },
            { "Rechts drehen", "D", "\u2192" },
            { "Schießen", "Leertaste", "Strg / R-Opt" },
    };

    private void drawControls(Graphics2D g, int x, int y, int width, int height) {
        // Hintergrund-Feld
        g.setColor(new Color(0, 0, 0, 110));
        g.fillRoundRect(x, y, width, height, 30, 30);
        g.setColor(new Color(255, 255, 255, 160));
        g.setStroke(new BasicStroke(3));
        g.drawRoundRect(x, y, width, height, 30, 30);

        int col2 = x + 285; // Spieler 1 (zentriert)
        int col3 = x + 435; // Spieler 2 (zentriert)

        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 36));
        drawCentered(g, "Steuerung", x + width / 2, y + 50);

        // Spaltenköpfe
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        drawCentered(g, "Spieler 1", col2, y + 95);
        drawCentered(g, "Spieler 2", col3, y + 95);

        g.setColor(new Color(255, 255, 255, 120));
        g.drawLine(x + 20, y + 110, x + width - 20, y + 110);

        // Zeilen
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        int rowY = y + 145;
        for (String[] row : CONTROLS) {
            drawShadowed(g, row[0], x + 25, rowY);
            drawCentered(g, row[1], col2, rowY);
            drawCentered(g, row[2], col3, rowY);
            rowY += 40;
        }
    }

    private void drawCentered(Graphics2D g, String text, int centerX, int y) {
        drawShadowed(g, text, centerX - g.getFontMetrics().stringWidth(text) / 2, y);
    }

    // Weißer Text mit Schatten, der Schatten wächst mit der Schriftgröße
    private void drawShadowed(Graphics2D g, String text, int x, int y) {
        int shadow = Math.max(2, g.getFont().getSize() / 18);
        g.setColor(new Color(0, 0, 0, 120));
        g.drawString(text, x + shadow, y + shadow);
        g.setColor(Color.WHITE);
        g.drawString(text, x, y);
    }

    @Override
    public void destroy() {
    }

}
