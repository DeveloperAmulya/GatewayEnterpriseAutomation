package com.gatewayenterprise.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.gatewayenterprise.constants.FrameworkConstants;

public final class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        try (FileInputStream fis = new FileInputStream(FrameworkConstants.CONFIG_FILE_PATH)) {

            properties.load(fis);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load config.properties file from : "
                            + FrameworkConstants.CONFIG_FILE_PATH,
                    e);

        }

    }

    private ConfigReader() {
    }

    public static String getProperty(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {

            throw new RuntimeException(
                    "Property '" + key + "' not found in config.properties");

        }

        return value.trim();

    }

    public static int getInt(String key) {

        return Integer.parseInt(getProperty(key));

    }

    public static boolean getBoolean(String key) {

        return Boolean.parseBoolean(getProperty(key));

    }

}