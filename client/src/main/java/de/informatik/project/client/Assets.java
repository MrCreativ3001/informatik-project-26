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

    private static void loadMultipleTanks(Map<Player, BufferedImage> images, String prefix) throws IOException {
        for (Player player : Player.allPlayers()) {
            String name = player.getColorName();
            String path = prefix + name + ".png";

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

        loadMultipleTanks(tankImages, "tank_");
    }
}
