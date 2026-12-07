package de.informatik.project.client;

import java.awt.Image;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import de.informatik.project.client.game.Player;
import de.informatik.project.client.game.Tile.TileType;

public class Assets {

    public Image icon;
    public Image sand;
    public Image explosion;
    public Image[] explosionFrames = new Image[5];

    public Image heartFull;
    public Image heartHalf;
    public Image heartEmpty;

    public Map<Player, Image> tankImages = new HashMap<>();
    public Map<Player, Image> bulletImages = new HashMap<>();
    public Map<TileType, Image> wallImages = new HashMap<>();

    private static void loadMultipleImages(Map<Player, Image> images, String prefix, String suffix,
            boolean firstLetterIsCapatilized) throws IOException {
        for (Player player : Player.allPlayers()) {
            String name = player.getColorName();
            if (!firstLetterIsCapatilized) {
                name = name.toLowerCase();
            }

            String path = prefix + name + suffix;

            Image image = Utils.loadImage(path);

            images.put(player, image);
        }
    }

    public Assets() throws IOException {
        icon = Utils.loadImage("tank_huge.png");
        sand = Utils.loadImage("tileSand1.png");
        explosion = Utils.loadImage("explosion3.png");
        for (int i = 0; i < explosionFrames.length; i++) {
            explosionFrames[i] = Utils.loadImage("explosion" + (i + 1) + ".png");
        }

        heartFull = Utils.loadImage("HeartFull.png");
        heartHalf = Utils.loadImage("HeartHalf.png");
        heartEmpty = Utils.loadImage("HeartEmpty.png");

        loadMultipleImages(tankImages, "tank_", ".png", false);
        loadMultipleImages(bulletImages, "bullet", "2_outline.png", true);

        for (TileType wall : TileType.all()) {
            wallImages.put(wall, Utils.loadImage(wall.getPath()));
        }
    }
}
