package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;
import de.informatik.project.client.Utils;

public class Tank extends GameObject {

    private final Player player;

    private float angleRad;
    private float angleSpeedRad;
    private float throttle;
    private float x;
    private float y;

    public Tank(Player player) {
        this.player = player;
        this.x = 200;
        this.y = 200;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        // this.x += 1;
        this.angleRad += Utils.PI / 100;
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        g.translate(x, y);
        g.rotate(this.angleRad);

        g.drawImage(assets.tankImages.get(player), 0, 0, 100, 100, null);
    }

    /// Throttle ist ein Wert zwischen -1.0 und 1.0
    public void setThrottle(float throttle) {
        this.throttle = (float) Math.clamp(throttle, -1.0, 1.0);
    }

    public void setRotation(float angleRad) {
        this.angleRad = angleRad;
    }

    public void setRotationSpeed(float angleSpeedRad) {
        this.angleSpeedRad = angleSpeedRad;
    }
}
