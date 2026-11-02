package de.informatik.project.client.game;

import java.awt.Graphics;

import de.informatik.project.client.Assets;
import de.informatik.project.client.GameScene;

public class Tank extends GameObject {

    private final Player player;

    private float x;
    private float y;

    public Tank(Player player) {
        this.player = player;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        this.x += 1;
    }

    @Override
    public void draw(Graphics g, Assets assets) {
        g.drawImage(assets.tankImages.get(player), (int) x, (int) y, 100, 100, null);
    }
}
