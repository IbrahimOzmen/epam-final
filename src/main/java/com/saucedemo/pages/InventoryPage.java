package com.saucedemo.pages;

import com.saucedemo.locators.Locators.InventoryPageLocators;
import io.qameta.allure.Step;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {

    public InventoryPage() {
        super();
    }

    @Step("Check if inventory page is displayed")
    public boolean isInventoryPageDisplayed() {
        return isElementDisplayed(InventoryPageLocators.INVENTORY_CONTAINER);
    }

    public boolean isShoppingCartDisplayed() {
        return isElementDisplayed(InventoryPageLocators.SHOPPING_CART);
    }

    @Step("Click menu button")
    public void clickMenuButton() {
        clickToElement(InventoryPageLocators.MENU_BUTTON);
        wait.until(ExpectedConditions.attributeContains(InventoryPageLocators.MENU_WRAP, "aria-hidden", "false"));
        waitElementToBeClickable(InventoryPageLocators.LOGOUT_LINK);
    }

    @Step("Click logout")
    public LoginPage clickLogout() {
        clickToElement(InventoryPageLocators.LOGOUT_LINK);
        return new LoginPage();
    }

    @Step("Logout from application")
    public LoginPage logout() {
        clickMenuButton();
        return clickLogout();
    }
}
