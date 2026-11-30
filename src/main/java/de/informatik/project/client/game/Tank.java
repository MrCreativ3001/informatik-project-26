package de.informatik.project.client.game;

import java.awt.Graphics2D;

import javax.annotation.Nullable;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

public class Tank extends GameObject {

    private final Player player;

    private float angleRadians;
    private float angleSpeedRadiansPerSecond;
    private float throttle;

    private boolean isShooting = false;
    private float shootCooldown = 0.0f;

    private float health;

    public Tank(Player player, float x, float y) {
        super(x, y, Consts.TANK_WIDTH, Consts.TANK_HEIGHT);
        this.player = player;
        this.health = Consts.TANK_START_HEALTH;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        this.angleRadians += angleSpeedRadiansPerSecond * deltaSeconds;

        float moveX = (float) Math.cos(this.angleRadians) * throttle * Consts.TANK_UNITS_PER_SECOND * deltaSeconds;
        float moveY = (float) Math.sin(this.angleRadians) * throttle * Consts.TANK_UNITS_PER_SECOND * deltaSeconds;
        this.move(scene, moveX, moveY);

        this.shootCooldown -= deltaSeconds;
        if (this.isShooting) {
            this.tryShoot(scene);
        }
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        Graphics2D tankGraphics = (Graphics2D) g.create();
        this.drawTank(tankGraphics, assets);
        tankGraphics.dispose();

        drawHealthBar(g, assets);
    }

    private void drawTank(Graphics2D g, Assets assets) {
        float widthHalf = getWidth() / 2;
        float heightHalf = getHeight() / 2;

        g.translate(
                getX() + widthHalf,
                getY() + heightHalf);
        g.rotate(this.angleRadians - (Math.PI / 2));
        g.drawImage(assets.tankImages.get(player), (int) -widthHalf, (int) -heightHalf, (int) getWidth(),
                (int) getHeight(),
                null);
    }

    private void drawHealthBar(Graphics2D g, Assets assets) {
        int MAX_PLAYERS = 2;

        // Y Position der Herzen
        float healthbarY = Consts.HEALTHBAR_Y_POSITION_PERCENTAGE * Consts.WINDOW_HEIGHT;

        // Abstand vom Rand der Herzen
        float healthbarMargin = Consts.HEALTHBAR_MARGIN_PERCENTAGE * Consts.WINDOW_WIDTH;
        // Abstand zwischen den einzelnen Lebensbalken
        float healthbarSpacing = Consts.HEALTHBAR_SPACING_PERCENTAGE * Consts.WINDOW_WIDTH;
        // Breite der ganzen Herzen
        float healthbarWidth = (Consts.WINDOW_WIDTH - (healthbarMargin * 2) - (healthbarSpacing * (MAX_PLAYERS - 1)))
                / MAX_PLAYERS;

        int playerNumber = this.player.getIndex();

        // Anfangs X-Position der Herzen
        float healthbarX = healthbarMargin + ((healthbarWidth + healthbarSpacing) * playerNumber);

        // Breite pro Herz
        float heartWidth = healthbarWidth / Consts.TANK_START_HEALTH * 2;

        for (int i = 0; i < Consts.TANK_START_HEALTH / 2; i++) {
            float heartX = healthbarX + (i * heartWidth);

            boolean isHalf = this.health >= ((i + 1) * 2) - 1;
            boolean isFull = this.health >= (i + 1) * 2;

            if (isFull) {
                g.drawImage(assets.heartFull, (int) heartX, (int) healthbarY, (int) heartWidth, (int) heartWidth, null);
            } else if (isHalf) {
                g.drawImage(assets.heartHalf, (int) heartX, (int) healthbarY, (int) heartWidth, (int) heartWidth, null);
            } else {
                g.drawImage(assets.heartEmpty, (int) heartX, (int) healthbarY, (int) heartWidth, (int) heartWidth,
                        null);
            }
        }
    }

    public void setShooting(boolean shooting) {
        this.isShooting = shooting;
    }

    public void tryShoot(GameScene scene) {
        if (this.shootCooldown > 0.0f) {
            return;
        }

        float tankMiddleX = this.x + getWidth() / 2.0f;
        float tankMiddleY = this.y + getHeight() / 2.0f;
        // Abstand von der Panzermitte bis zur Rohrspitze plus halbe Kugellänge,
        // damit die Kugel komplett vor dem Rohr erscheint
        float spawnDistance = getHeight() / 2.0f + Consts.BULLET_HEIGHT / 2.0f;

        float spawnX = tankMiddleX + (float) Math.cos(this.angleRadians) * spawnDistance;
        float spawnY = tankMiddleY + (float) Math.sin(this.angleRadians) * spawnDistance;

        Bullet bullet = new Bullet(this.player, spawnX, spawnY, this.angleRadians);
        scene.addObject(bullet);

        this.shootCooldown = Consts.TANK_SHOOT_COOLDOWN_SECONDS;
    }

    @Override
    public boolean tryDamage(GameScene scene, @Nullable GameObject obj, float damage) {
        this.health -= damage;

        if (!this.isAlive()) {
            scene.onPlayerDied(this);
        }

        return true;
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

    public boolean isAlive() {
        return this.health > 0.0f;
    }

    public float getHealth() {
        return health;
    }

    public void setHealth(float health) {
        this.health = health;
    }

    public Player getPlayer() {
        return player;
    }
}
