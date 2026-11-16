package de.informatik.project.client.game;

import java.awt.Graphics2D;
import java.awt.Image;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

public class Wall extends GameObject {

    public enum WallType {
        MetalCrate("crateMetal.png");

        public static WallType[] all() {
            return new WallType[] { MetalCrate };
        }

        private String path;

        private WallType(String path) {
            this.path = path;
        }

        public String getPath() {
            return path;
        }
    }

    private final WallType type;

    public Wall(WallType type, float x, float y) {
        super(x, y, Consts.WALL_SIZE, Consts.WALL_SIZE);
        this.type = type;
    }

    @Override
    public void update(GameScene scene, float deltaSeconds) {
        // leer
    }

    @Override
    public void draw(Graphics2D g, Assets assets) {
        Image image = assets.wallImages.get(type);

        g.drawImage(image, (int) x, (int) y, (int) width, (int) height, null);
    }
}
