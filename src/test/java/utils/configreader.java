package utils;

import java.io.InputStream;
import java.util.Properties;

public class configreader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();
            InputStream input = configreader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }

            prop.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}