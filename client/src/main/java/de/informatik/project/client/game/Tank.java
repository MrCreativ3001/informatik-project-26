package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

public class Tank extends GameObject {

    private final Player player;

    private float angleRadians;
    private float angleSpeedRadiansPerSecond;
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
        this.angleRadians += angleSpeedRadiansPerSecond * deltaSeconds;

        this.x += Math.cos(this.angleRadians) * throttle;
        this.y += Math.sin(this.angleRadians) * throttle;
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        int widthHalf = Consts.TANK_WIDTH / 2;
        int heightHalf = Consts.TANK_HEIGHT / 2;

        g.translate(
                x + widthHalf,
                y + heightHalf);
        g.rotate(this.angleRadians);

        g.drawImage(assets.tankImages.get(player), -widthHalf, -heightHalf, Consts.TANK_WIDTH, Consts.TANK_HEIGHT,
                null);
    }

    /// Throttle ist ein Wert zwischen -1.0 und 1.0
    public void setThrottle(float throttle) {
        this.throttle = (float) Math.clamp(throttle, -1.0, 1.0);
    }

    public void setRotation(float angleRad) {
        this.angleRadians = angleRad;
    }

    public void setRotationSpeed(float angleSpeedRadiansPerSecond) {
        this.angleSpeedRadiansPerSecond = angleSpeedRadiansPerSecond;
        System.out.println(this.angleSpeedRadiansPerSecond + " ," + this.angleRadians);
    }

    public Player getPlayer() {
        return player;
    }
}
