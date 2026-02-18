package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private static Properties properties;

    static {
        try {
            String path = "src/test/resources/config.properties";
            FileInputStream ip = new FileInputStream(path);
            properties = new Properties();
            properties.load(ip);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Configuration properties file cannot be found at src/test/resources/config.properties");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
