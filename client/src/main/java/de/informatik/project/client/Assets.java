package de.informatik.project.client;

import java.awt.Image;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import de.informatik.project.client.game.Player;
import de.informatik.project.client.game.Wall.WallType;

public class Assets {

    public Image icon;

    public Map<Player, Image> tankImages = new HashMap<>();
    public Map<Player, Image> bulletImages = new HashMap<>();
    public Map<WallType, Image> wallImages = new HashMap<>();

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

        loadMultipleImages(tankImages, "tank_", ".png", false);
        loadMultipleImages(bulletImages, "bullet", "2_outline.png", true);

        for (WallType wall : WallType.all()) {
            wallImages.put(wall, Utils.loadImage(wall.getPath()));
        }
    }
}
