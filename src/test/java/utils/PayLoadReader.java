package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PayLoadReader {
    private static Properties payloadProperties;

    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/data/payload.properties");
            payloadProperties = new Properties();
            payloadProperties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load payload.properties file: " + e.getMessage());
        }
    }

    public static String get(String key) {
        return payloadProperties.getProperty(key);
    }
}
