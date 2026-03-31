package com.saucedemo.pages;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {

    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    protected WebDriver driver;
    protected WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, ConfigManager.getExplicitWaitTimeout());
    }

    public String getPageUrl() {
        return driver.getCurrentUrl();
    }

    protected WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    protected void clickToElement(By locator) {
        waitElementToBeClickable(locator).click();
    }

    protected void goToUrl(String url) {
        logger.info("Navigating to: {}", url);
        driver.get(url);
    }

    protected WebElement waitElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement waitElementVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected String getText(By locator) {
        return waitElementToBeClickable(locator).getText();
    }

    protected void type(By locator, String text) {
        WebElement element = waitElementVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            return findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
