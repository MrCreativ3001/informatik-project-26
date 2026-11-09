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

    public Tank(Player player) {
        super(200, 200, Consts.TANK_WIDTH, Consts.TANK_HEIGHT);
        this.player = player;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        this.angleRadians += angleSpeedRadiansPerSecond * deltaSeconds;

        this.x += Math.cos(this.angleRadians) * throttle * Consts.TANK_UNITS_PER_SECOND * deltaSeconds;
        this.y += Math.sin(this.angleRadians) * throttle * Consts.TANK_UNITS_PER_SECOND * deltaSeconds;
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        float widthHalf = Consts.TANK_WIDTH / 2;
        float heightHalf = Consts.TANK_HEIGHT / 2;

        g.translate(
                getX() + widthHalf,
                getY() + heightHalf);
        g.rotate(this.angleRadians - (Math.PI / 2));
        g.drawImage(assets.tankImages.get(player), (int) -widthHalf, (int) -heightHalf, (int) getWidth(),
                (int) getHeight(),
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
