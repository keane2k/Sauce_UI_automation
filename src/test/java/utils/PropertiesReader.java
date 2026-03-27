package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesReader {
    private static Properties properties;

    static {
        try {
            FileInputStream input = new FileInputStream("src/test/resources/properties");

            properties = new Properties();
            properties.load(input);

            input.close();
        } catch (Exception e) {
            throw new RuntimeException("Konfiqurasiya faylı oxuna bilmədi!");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}