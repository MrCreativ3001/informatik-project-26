package de.informatik.project.client.game;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RenderingHints;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;

/// Kleiner Home-Knopf im Spiel, führt zurück zum Menü.
/// - Ist ein Spielobjekt ohne Kollision, damit die Panzer darüber fahren können
/// - Gleicher Stil wie der StartButton
public class HomeButton extends GameObject {

    private boolean hovered = false;
    private boolean pressed = false;

    public HomeButton(float x, float y, float size) {
        super(x, y, size, size);
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        // leer
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = (int) getX();
        int y = (int) getY();
        int w = (int) getWidth();
        int h = (int) getHeight();

        Color background = new Color(60, 65, 50);
        if (pressed) {
            background = new Color(40, 42, 32);
        } else if (hovered) {
            background = new Color(85, 92, 70);
        }

        // Hintergrund und Rand wie beim StartButton
        g.setColor(background);
        g.fillRoundRect(x + 2, y + 2, w - 4, h - 4, 18, 18);
        g.setColor(new Color(255, 140, 30));
        g.setStroke(new BasicStroke(3));
        g.drawRoundRect(x + 2, y + 2, w - 4, h - 4, 18, 18);

        // Haus-Symbol mit Schatten
        int shadow = 2;
        g.setColor(new Color(0, 0, 0, 120));
        drawHouse(g, x + shadow, y + shadow, w, h, new Color(0, 0, 0, 0));
        g.setColor(Color.WHITE);
        drawHouse(g, x, y, w, h, background);
    }

    private void drawHouse(Graphics2D g, int x, int y, int w, int h, Color doorColor) {
        int centerX = x + w / 2;

        // Dach
        Polygon roof = new Polygon();
        roof.addPoint(centerX, y + h * 22 / 100);
        roof.addPoint(x + w * 80 / 100, y + h * 50 / 100);
        roof.addPoint(x + w * 20 / 100, y + h * 50 / 100);
        g.fillPolygon(roof);

        // Haus
        int bodyX = x + w * 30 / 100;
        int bodyY = y + h * 48 / 100;
        int bodyW = w * 40 / 100;
        int bodyH = h * 30 / 100;
        g.fillRect(bodyX, bodyY, bodyW, bodyH);

        // Tür
        if (doorColor.getAlpha() > 0) {
            Color previous = g.getColor();
            g.setColor(doorColor);
            int doorW = w * 12 / 100;
            int doorH = h * 16 / 100;
            g.fillRect(centerX - doorW / 2, bodyY + bodyH - doorH, doorW, doorH);
            g.setColor(previous);
        }
    }

    public boolean contains(int mouseX, int mouseY) {
        return mouseX >= getX() && mouseX <= getX() + getWidth()
                && mouseY >= getY() && mouseY <= getY() + getHeight();
    }

    public void setHovered(boolean hovered) {
        this.hovered = hovered;
    }

    public void setPressed(boolean pressed) {
        this.pressed = pressed;
    }

    public boolean isPressed() {
        return pressed;
    }

    @Override
    public boolean hasCollisions() {
        return false;
    }
}
