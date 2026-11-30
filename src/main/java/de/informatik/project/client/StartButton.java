package de.informatik.project.client;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;

import javax.swing.JButton;

/// gezeichneter knopf
public class StartButton extends JButton {

    private final Image bullet;
    private final Image explosion;

    public StartButton(String text, Image bullet, Image explosion) {
        super(text);
        this.bullet = bullet;
        this.explosion = explosion;

        // überschreiben des java designs
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);

        setFont(new Font(Font.SANS_SERIF, Font.BOLD, 32));
        setForeground(Color.WHITE);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Color background = new Color(60, 65, 50);
        if (getModel().isPressed()) {
            background = new Color(40, 42, 32);
        } else if (getModel().isRollover()) {
            background = new Color(85, 92, 70);
        }

        g.setColor(background);
        g.fillRoundRect(2, 2, w - 4, h - 4, 24, 24);
        g.setColor(new Color(255, 140, 30));
        g.setStroke(new BasicStroke(3));
        g.drawRoundRect(2, 2, w - 4, h - 4, 24, 24);

        // kugel und explosion nur, wenn bilder übergeben wurden
        if (bullet != null) {
            int bulletX = 38;
            int bulletY = h / 2;
            g.rotate(Math.PI / 2, bulletX, bulletY);
            g.drawImage(bullet, bulletX - 15, bulletY - 20, 30, 40, null);
            g.rotate(-Math.PI / 2, bulletX, bulletY);
        }

        if (explosion != null) {
            g.drawImage(explosion, w - 70, h / 2 - 28, 56, 56, null);
        }

        int textX = (w - g.getFontMetrics().stringWidth(getText())) / 2;
        int textY = h / 2 + g.getFontMetrics().getAscent() / 2 - 4;
        g.setColor(getForeground());
        g.drawString(getText(), textX, textY);
    }
}
