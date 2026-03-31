package com.saucedemo.hooks;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.driver.DriverManager;
import com.saucedemo.runners.TestRunner;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class CucumberHooks {

    private static final Logger logger = LogManager.getLogger(CucumberHooks.class);

    @Before
    public void setUp(Scenario scenario) {
        String browser = TestRunner.getBrowserForCurrentThread();
        if (browser == null) {
            browser = System.getProperty("browser", ConfigManager.getDefaultBrowser());
        }
        logger.info("Starting scenario: '{}' on browser: {}", scenario.getName(), browser);
        DriverManager.initDriver(browser);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            logger.error("Scenario FAILED: '{}'", scenario.getName());
            captureScreenshot(scenario);
        } else {
            logger.info("Scenario PASSED: '{}'", scenario.getName());
        }
        DriverManager.quitDriver();
    }

    private void captureScreenshot(Scenario scenario) {
        try {
            if (DriverManager.getDriver() != null) {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png",
                        scenario.getName() + "_" + DriverManager.getCurrentBrowser());
            }
        } catch (Exception e) {
            logger.error("Failed to capture screenshot: {}", e.getMessage());
        }
    }
}
