package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

public class Bullet extends GameObject {

    private final Player player;
    private final float angleRadians;

    public Bullet(Player player, float xMiddle, float yMiddle, float angleRadians) {
        super(xMiddle - Consts.BULLET_WIDTH / 2, yMiddle - Consts.BULLET_HEIGHT / 2, Consts.BULLET_WIDTH,
                Consts.BULLET_HEIGHT);
        this.player = player;
        this.angleRadians = angleRadians;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        this.x += (float) Math.cos(angleRadians) * Consts.BULLET_UNITS_PER_SECOND * deltaSeconds;
        this.y += (float) Math.sin(angleRadians) * Consts.BULLET_UNITS_PER_SECOND * deltaSeconds;

        for (Tank tank : allCollisionsWith(scene, Tank.class)) {
            if (tank.getPlayer() == getPlayer()) {
                continue;
            }

            tank.tryDamage(scene, this, 1.0f);
            explode(scene);
            return;
        }
        for (Tile tile : allCollisionsWith(scene, Tile.class)) {
            if (tile.hasCollisions()) {
                explode(scene);
                return;
            }
        }
    }

    /// Kugel entfernen und an ihrer Stelle eine Explosion zeigen
    private void explode(GameScene scene) {
        scene.removeObject(this);
        scene.addObject(new Explosion(x + width / 2, y + height / 2));
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        float widthHalf = getWidth() / 2;
        float heightHalf = getHeight() / 2;

        g.translate(
                getX() + widthHalf,
                getY() + heightHalf);
        g.rotate(this.angleRadians + (Math.PI / 2));
        g.drawImage(assets.bulletImages.get(player), (int) -widthHalf, (int) -heightHalf, (int) getWidth(),
                (int) getHeight(),
                null);
    }

    public Player getPlayer() {
        return player;
    }

}
