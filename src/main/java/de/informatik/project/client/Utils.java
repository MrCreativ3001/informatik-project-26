package de.informatik.project.client;

import java.awt.Image;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

public class Utils {
    public static InputStream getFileAsStream(String path) throws IOException {
        InputStream stream = Utils.class.getClassLoader().getResourceAsStream(path);
        if (stream == null) {
            throw new FileNotFoundException("File \"" + path + "\" was not found!");
        }
        return stream;
    }

    public static Image loadImage(String path) throws IOException {
        InputStream stream = getFileAsStream(path);

        Image image;
        try {
            image = ImageIO.read(stream);
        } catch (IOException e) {
            IOException fileException = new IOException("Failed to load file \"" + path + "\" as image!", e);
            throw fileException;
        } finally {
            stream.close();
        }

        return image;
    }

    public static void logInfo(String text) {
        System.out.println(text);
    }

    public static void logDebug(String text) {
        // System.out.println(text);
    }

    public static long getTimeMillis() {
        return System.currentTimeMillis();
    }

    public static boolean isColliding(float x1, float w1, float x2, float w2) {
        return (x1 + w1) > x2 && (x2 + w2) > x1;
    }
}
