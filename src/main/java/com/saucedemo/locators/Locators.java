package com.saucedemo.locators;

import org.openqa.selenium.By;

public final class Locators {

    private Locators() {
    }

    public static final class LoginPageLocators {
        public static final By USERNAME_INPUT = By.cssSelector("[data-test='username']");
        public static final By PASSWORD_INPUT = By.cssSelector("[data-test='password']");
        public static final By LOGIN_BUTTON = By.cssSelector("[data-test='login-button']");
        public static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
        public static final By LOGIN_LOGO = By.cssSelector(".login_logo");

        private LoginPageLocators() {
        }
    }

    public static final class InventoryPageLocators {
        public static final By INVENTORY_CONTAINER = By.cssSelector(".inventory_container");
        public static final By MENU_BUTTON = By.xpath("//button[@id='react-burger-menu-btn']");
        public static final By LOGOUT_LINK = By.xpath("//a[@id='logout_sidebar_link']");
        public static final By SHOPPING_CART = By.cssSelector("[data-test='shopping-cart-link']");
        public static final By MENU_WRAP = By.cssSelector(".bm-menu-wrap");

        private InventoryPageLocators() {
        }
    }
}
