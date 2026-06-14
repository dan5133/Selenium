package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public Properties init_prop() {
        prop = load();
        return prop;
    }

    public static String getProperty(String key) {
        if (prop == null) {
            prop = load();
        }
        return prop.getProperty(key);
    }

    private static Properties load() {
        Properties p = new Properties();
        try {
            FileInputStream ip = new FileInputStream("src\\test\\resources\\config\\config.properties");
            p.load(ip);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return p;
    }
}
