
package com.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties prop = new Properties();

    // Private constructor prevents object creation
    private ConfigManager() {
    }

    // Static block executes only once when the class loads
    static {

        // Read environment from Maven command line
        String env = System.getProperty("env", "dev")
                .trim()
                .toLowerCase();

        String path;

        // Select configuration file based on environment
        switch (env) {

            case "dev" -> path = "Config/config.dev.properties";

            case "qa" -> path = "Config/config.qa.properties";

            case "uat" -> path = "Config/config.uat.properties";

            default -> throw new IllegalArgumentException(
                    "Invalid environment: " + env);
        }

        // Load the selected properties file
        try (InputStream input =
                     ConfigManager.class.getClassLoader()
                             .getResourceAsStream(path)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Configuration file not found: " + path);
            }

            prop.load(input);

            System.out.println("Environment loaded: " + env);
            System.out.println("Configuration file: " + path);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to load configuration: " + path, e);
        }
    }

    // Reusable method to retrieve property values
    public static String getProperty(String key) {

        String value = prop.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Property not found or empty: " + key);
        }

        return value.trim();
    }
}
