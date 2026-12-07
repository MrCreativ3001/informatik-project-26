package de.informatik.project.client.game;

import java.awt.Graphics2D;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

/// Kleine Explosion beim Einschlag einer Kugel, spielt die Bilder einmal ab
public class Explosion extends GameObject {

    private float timeSeconds = 0.0f;

    public Explosion(float xMiddle, float yMiddle) {
        super(xMiddle - Consts.EXPLOSION_SIZE / 2, yMiddle - Consts.EXPLOSION_SIZE / 2, Consts.EXPLOSION_SIZE,
                Consts.EXPLOSION_SIZE);
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        this.timeSeconds += deltaSeconds;

        if (this.timeSeconds >= Consts.EXPLOSION_DURATION_SECONDS) {
            scene.removeObject(this);
        }
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        // Welches Bild gerade angezeigt wird
        int frame = (int) (this.timeSeconds / Consts.EXPLOSION_DURATION_SECONDS * assets.explosionFrames.length);
        frame = Math.min(frame, assets.explosionFrames.length - 1);

        g.drawImage(assets.explosionFrames[frame], (int) x, (int) y, (int) width, (int) height, null);
    }

    @Override
    public boolean hasCollisions() {
        return false;
    }
}
