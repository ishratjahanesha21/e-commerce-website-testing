package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads test configuration from config.properties.
 * Centralizes all config values so tests never have hardcoded URLs or credentials.
 */
public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    static {
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties from: " + CONFIG_PATH, e);
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("base.url", "https://www.saucedemo.com");
    }

    public static String getUsername() {
        return properties.getProperty("username", "standard_user");
    }

    public static String getPassword() {
        return properties.getProperty("password", "secret_sauce");
    }

    public static String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless", "false"));
    }

    public static int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicit.wait", "10"));
    }
}
