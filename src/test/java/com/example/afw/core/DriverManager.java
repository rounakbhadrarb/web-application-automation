package com.example.afw.core;

import io.github.bonigarcia.wdm.WebDriverManager;

// import java.io.IOException;
// import java.nio.file.Files;
// import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverManager {
    private DriverManager() {}

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void setDriver(WebDriver driver) {
        tlDriver.set(driver);
    }

    public static void initDriver(String browser, boolean headless) {
        if (getDriver() != null) return;

        switch (browser.toLowerCase()) {
            case "firefox" -> {
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions fo = new FirefoxOptions();
                if (headless) fo.addArguments("-headless");
                setDriver(new FirefoxDriver(fo));
            }
            case "edge" -> {
                WebDriverManager.edgedriver().setup();
                EdgeOptions eo = new EdgeOptions();
                if (headless) eo.addArguments("--headless=new");
                setDriver(new EdgeDriver(eo));
            }
            default -> {
                WebDriverManager.chromedriver().setup();
                //Path tempProfile = null;
                // try {
                //     tempProfile = Files.createTempDirectory("chrome-profile");
                // } catch (IOException e) {
                //     // TODO Auto-generated catch block
                //     e.printStackTrace();
                // }
                ChromeOptions co = new ChromeOptions();
                //co.addArguments("--user-data-dir=" + tempProfile.toAbsolutePath().toString());
                Map<String, Object> prefs = new HashMap<>();
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                prefs.put("autofill.profile_enabled", false);
                prefs.put("autofill.credit_card_enabled", false);

                co.setExperimentalOption("prefs", prefs);

                // Block Chrome prompts
                co.addArguments("--disable-popup-blocking");
                co.addArguments("--disable-notifications");
                co.addArguments("--disable-infobars");
                co.addArguments("--no-first-run");
                co.addArguments("--no-default-browser-check");
                co.addArguments("--disable-save-password-bubble");
                co.addArguments("--disable-features=AutofillSaveCard,AutofillServerCommunication");
                if (headless) co.addArguments("--headless=new");
                co.addArguments("--start-maximized");
                setDriver(new ChromeDriver(co));
            }
        }
    }

    public static void quit() {
        if (getDriver() != null) {
            getDriver().quit();
            tlDriver.remove();
        }
    }
}
