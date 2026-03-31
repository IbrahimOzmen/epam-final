package com.saucedemo.pages;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.locators.Locators.LoginPageLocators;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {

    public LoginPage() {
        super();
    }

    @Step("Open login page")
    public void open() {
        goToUrl(ConfigManager.getBaseUrl());
        waitElementVisibility(LoginPageLocators.LOGIN_LOGO);
    }

    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        type(LoginPageLocators.USERNAME_INPUT, username);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        type(LoginPageLocators.PASSWORD_INPUT, password);
    }

    @Step("Click login button")
    public void clickLoginButton() {
        clickToElement(LoginPageLocators.LOGIN_BUTTON);
    }

    @Step("Login with credentials: {username}")
    public InventoryPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        return new InventoryPage();
    }

    @Step("Attempt login expecting error: {username}")
    public void loginExpectingError(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    @Step("Login with empty username")
    public void loginWithEmptyUsername(String password) {
        findElement(LoginPageLocators.USERNAME_INPUT).clear();
        enterPassword(password);
        clickLoginButton();
    }

    @Step("Login with empty password")
    public void loginWithEmptyPassword(String username) {
        enterUsername(username);
        findElement(LoginPageLocators.PASSWORD_INPUT).clear();
        clickLoginButton();
    }

    public String getErrorMessage() {
        return getText(LoginPageLocators.ERROR_MESSAGE);
    }

    public boolean isErrorMessageDisplayed() {
        return isElementDisplayed(LoginPageLocators.ERROR_MESSAGE);
    }

    public boolean isLoginLogoDisplayed() {
        return isElementDisplayed(LoginPageLocators.LOGIN_LOGO);
    }

    public boolean isLoginButtonDisplayed() {
        return isElementDisplayed(LoginPageLocators.LOGIN_BUTTON);
    }
}
