package de.informatik.project.client.game;

import java.awt.Graphics2D;
import java.awt.Image;

import de.informatik.project.client.Assets;
import de.informatik.project.client.Consts;
import de.informatik.project.client.GameScene;

public class Tile extends GameObject {

    public enum TileType {
        Sand("tileSand1.png", false),
        MetalCrate("crateMetal.png", true);

        public static TileType[] all() {
            return new TileType[] { Sand, MetalCrate };
        }

        private String path;
        private boolean collisions;

        private TileType(String path, boolean collisions) {
            this.path = path;
            this.collisions = collisions;
        }

        public String getPath() {
            return path;
        }

        public boolean hasCollisions() {
            return this.collisions;
        }
    }

    private final TileType type;

    public Tile(TileType type, float x, float y) {
        super(x, y, Consts.TILE_SIZE, Consts.TILE_SIZE);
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

    @Override
    public boolean hasCollisions() {
        return type.hasCollisions();
    }
}
