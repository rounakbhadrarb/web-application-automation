package com.example.afw.utils;

import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties p = new Properties();
    static {
        try (InputStream is = Config.class.getClassLoader()
                .getResourceAsStream("config/config.properties")) {
            p.load(is);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
    public static String baseUrl() { return p.getProperty("baseUrl"); }
    public static String browser() { return p.getProperty("browser", "chrome"); }
    public static boolean headless() { return Boolean.parseBoolean(p.getProperty("headless","false")); }
    public static long timeout() { return Long.parseLong(p.getProperty("timeout","10")); }
    public static String screenshotsPath() { return p.getProperty("screenshots.path","reports/screenshots"); }
}
