package com.saucedemo.driver;

import com.saucedemo.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverManager {

    private static final Logger logger = LogManager.getLogger(DriverManager.class);

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<String> browserThreadLocal = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static String getCurrentBrowser() {
        return browserThreadLocal.get();
    }

    public static void initDriver(String browser) {
        String browserType = browser != null ? browser.toLowerCase() : ConfigManager.getDefaultBrowser();
        logger.info("Initializing {} WebDriver", browserType);

        WebDriver driver;
        switch (browserType) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "edge":
                driver = createEdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserType);
        }

        configureDriver(driver);
        driverThreadLocal.set(driver);
        browserThreadLocal.set(browserType);
    }

    private static <T extends ChromiumOptions<T>> void applyCommonOptions(T options) {
        if (ConfigManager.isHeadlessMode()) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--start-maximized",
                "--disable-extensions",
                "--disable-popup-blocking",
                "--disable-infobars");

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("autofill.profile_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
    }

    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        applyCommonOptions(options);
        options.addArguments("--remote-allow-origins=*");
        return new ChromeDriver(options);
    }

    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        applyCommonOptions(options);
        return new EdgeDriver(options);
    }

    private static void configureDriver(WebDriver driver) {
        driver.manage().timeouts().pageLoadTimeout(ConfigManager.getPageLoadTimeout());
    }

    public static void quitDriver() {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            browserThreadLocal.remove();
        }
    }
}
