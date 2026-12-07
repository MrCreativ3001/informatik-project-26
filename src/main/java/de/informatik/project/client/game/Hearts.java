package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

public class Hearts extends GameObject {

    private static int getHealthbarX(Player player) {
        int MAX_PLAYERS = 2;

        // Abstand vom Rand der Herzen
        float healthbarMargin = Consts.HEALTHBAR_MARGIN_PERCENTAGE * Consts.WINDOW_WIDTH;
        // Abstand zwischen den einzelnen Lebensbalken
        float healthbarSpacing = Consts.HEALTHBAR_SPACING_PERCENTAGE * Consts.WINDOW_WIDTH;
        // Breite der ganzen Herzen
        float healthbarWidth = (Consts.WINDOW_WIDTH - (healthbarMargin * 2) - (healthbarSpacing * (MAX_PLAYERS - 1)))
                / MAX_PLAYERS;

        // Anfangs X-Position der Herzen
        float healthbarX = healthbarMargin + ((healthbarWidth + healthbarSpacing) * player.getIndex());

        return (int) healthbarX;
    }

    private static int getHealthbarWidth(Player player) {
        int MAX_PLAYERS = 2;

        // Abstand vom Rand der Herzen
        float healthbarMargin = Consts.HEALTHBAR_MARGIN_PERCENTAGE * Consts.WINDOW_WIDTH;
        // Abstand zwischen den einzelnen Lebensbalken
        float healthbarSpacing = Consts.HEALTHBAR_SPACING_PERCENTAGE * Consts.WINDOW_WIDTH;
        // Breite der ganzen Herzen
        float healthbarWidth = (Consts.WINDOW_WIDTH - (healthbarMargin * 2) - (healthbarSpacing * (MAX_PLAYERS - 1)))
                / MAX_PLAYERS;

        return (int) healthbarWidth;
    }

    private final Tank tank;

    public Hearts(Tank tank) {
        super(
                getHealthbarX(tank.getPlayer()),
                Consts.HEALTHBAR_Y_POSITION_PERCENTAGE * Consts.WINDOW_HEIGHT,
                getHealthbarWidth(tank.getPlayer()),
                getHealthbarWidth(tank.getPlayer()) * Consts.TANK_START_HEALTH);
        this.tank = tank;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        // leer
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        // Breite pro Herz
        float heartWidth = this.getWidth() / Consts.TANK_START_HEALTH * 2;

        for (int i = 0; i < Consts.TANK_START_HEALTH / 2; i++) {
            float heartX = this.getX() + (i * heartWidth);

            int health = (int) this.tank.getHealth();

            boolean isHalf = health >= ((i + 1) * 2) - 1;
            boolean isFull = health >= (i + 1) * 2;

            if (isFull) {
                g.drawImage(assets.heartFull, (int) heartX, (int) this.getY(), (int) heartWidth, (int) heartWidth,
                        null);
            } else if (isHalf) {
                g.drawImage(assets.heartHalf, (int) heartX, (int) this.getY(), (int) heartWidth, (int) heartWidth,
                        null);
            } else {
                g.drawImage(assets.heartEmpty, (int) heartX, (int) this.getY(), (int) heartWidth, (int) heartWidth,
                        null);
            }
        }
    }

    @Override
    public boolean hasCollisions() {
        return false;
    }

}
