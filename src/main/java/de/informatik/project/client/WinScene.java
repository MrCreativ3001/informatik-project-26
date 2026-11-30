package de.informatik.project.client;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;

import de.informatik.project.client.game.Player;

public class WinScene extends Scene {

    private final ClientApp app;
    private final Player winner;

    public WinScene(ClientApp app, Player winner) {
        this.app = app;
        this.winner = winner;

        // knopf position
        this.setLayout(null);

        // gleicher knopf, aber ohne kugel und explosion
        StartButton menuButton = new StartButton("ZUM MENÜ", null, null);
        menuButton.setBounds(500, 550, 280, 80); // x, y, Breite, Höhe
        menuButton.addActionListener(this::onMenu);
        this.add(menuButton);
    }

    public void onMenu(ActionEvent e) {
        Utils.logInfo("Menü gedrückt");

        app.setScene(new MainMenuScene(app));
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

        String message = winner.getColorNameGerman() + " hat gewonnen!";
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 72));
        int titleX = (Consts.WINDOW_WIDTH - g.getFontMetrics().stringWidth(message)) / 2; // zentriert
        g.setColor(new Color(0, 0, 0, 120));
        g.drawString(message, titleX + 4, 134);
        g.setColor(Color.WHITE);
        g.drawString(message, titleX, 130);

        // panzer vom gewinner
        g.drawImage(assets.tankImages.get(winner), 564, 258, 152, 184, null);
    }

    @Override
    public void destroy() {
    }
}
