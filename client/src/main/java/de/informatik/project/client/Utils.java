package de.informatik.project.client;

import java.io.InputStream;

import javax.annotation.Nullable;

public class Utils {
    public static final float PI = 3.14f;

    public static @Nullable InputStream getFileAsStream(String path) {
        return Utils.class.getClassLoader().getResourceAsStream(path);
    }

    public static void logInfo(String text) {
        System.out.println(text);
    }

    public static void logDebug(String text) {
        System.out.println(text);
    }

    public static float getTimeSeconds() {
        return System.currentTimeMillis() / 1000.0f;
    }
}
