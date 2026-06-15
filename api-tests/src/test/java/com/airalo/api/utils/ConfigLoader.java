package com.airalo.api.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static final String filePath = "config.properties";
    private static final Properties config = new Properties();

    private ConfigLoader() {
    }

    private static void loadConfig(String path) {
        try {
            InputStream inputStream = ClassLoader.getSystemResourceAsStream(path);
            if (inputStream == null) {
                throw new RuntimeException("config.properties not found");
            }
            config.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException(
                    String.format("Could not find resource at path: %s", path)
            );
        }
    }

    public static String getProperty(String key) {
        if (config.isEmpty()) {
            loadConfig(filePath);
        }
        return config.getProperty(key);
    }
}
