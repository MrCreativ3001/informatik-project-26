package de.informatik.project.client;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;

import de.informatik.project.client.game.Player;

public class Assets {

    public BufferedImage image;
    public Map<Player, BufferedImage> tankImages = new HashMap<>();
    public Map<Player, BufferedImage> bulletImages = new HashMap<>();

    private static void loadMultipleImages(Map<Player, BufferedImage> images, String prefix, String suffix,
            boolean firstLetterIsCapatilized) throws IOException {
        for (Player player : Player.allPlayers()) {
            String name = player.getColorName();
            if (!firstLetterIsCapatilized) {
                name = name.toLowerCase();
            }

            String path = prefix + name + suffix;

            InputStream stream = Utils.getFileAsStream(path);
            if (stream == null) {
                throw new FileNotFoundException("File \"" + path + "\" was not found!");
            }
            BufferedImage image = ImageIO.read(stream);

            images.put(player, image);
        }
    }

    public Assets() throws IOException {
        image = ImageIO.read(Utils.getFileAsStream("explosion2.png"));

        loadMultipleImages(tankImages, "tank_", ".png", false);
        loadMultipleImages(bulletImages, "bullet", "2_outline.png", true);
    }
}
