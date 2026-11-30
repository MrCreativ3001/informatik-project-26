package de.informatik.project.client;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;

import de.informatik.project.client.game.Player;

public class WinScene extends Scene {

    private Player winner;

    private JButton playAgainButton;

    public WinScene(Player winner) {
        this.winner = winner;

        // this.add(playAgainButton);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics;

        // Zeichne Text
        String message = winner.getColorNameGerman() + " hat Gewonnen!";
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 72));
        int titleX = (Consts.WINDOW_WIDTH - g.getFontMetrics().stringWidth(message))
                / 2; // zentriert
        g.setColor(new Color(0, 0, 0, 120));
        g.drawString(message, titleX + 4, 134);
        g.setColor(Color.WHITE);
        g.drawString(message, titleX, 130);
    }

    @Override
    public void destroy() {
    }
}
