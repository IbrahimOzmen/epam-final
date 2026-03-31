package com.saucedemo.steps;

import com.saucedemo.config.ConfigManager;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private static final String BASE_URL = ConfigManager.getBaseUrl() + "/";
    private static final String INVENTORY_URL = ConfigManager.getBaseUrl() + "/inventory.html";

    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage = new LoginPage();
        loginPage.open();
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should be visible");
        Assert.assertEquals(loginPage.getPageUrl(), BASE_URL, "Should be on the login page URL");
    }

    @When("the user logs in as {string} with password {string}")
    public void theUserLogsIn(String username, String password) {
        inventoryPage = loginPage.login(username, password);
    }

    @When("the user attempts to log in as {string} with password {string}")
    public void theUserAttemptsToLogIn(String username, String password) {
        loginPage.loginExpectingError(username, password);
    }

    @When("the user attempts to log in with an empty username and password {string}")
    public void theUserAttemptsToLogInWithEmptyUsername(String password) {
        loginPage.loginWithEmptyUsername(password);
    }

    @When("the user attempts to log in as {string} with an empty password")
    public void theUserAttemptsToLogInWithEmptyPassword(String username) {
        loginPage.loginWithEmptyPassword(username);
    }

    @When("the user logs out")
    public void theUserLogsOut() {
        loginPage = inventoryPage.logout();
    }

    @Then("the inventory page should be displayed")
    public void theInventoryPageShouldBeDisplayed() {
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed(),
                "Inventory page should be displayed after successful login");
        Assert.assertEquals(inventoryPage.getPageUrl(), INVENTORY_URL,
                "URL should be the inventory page URL");
    }

    @And("the shopping cart icon should be visible")
    public void theShoppingCartIconShouldBeVisible() {
        Assert.assertTrue(inventoryPage.isShoppingCartDisplayed(),
                "Shopping cart should be visible on the inventory page");
    }

    @Then("the login page should be displayed")
    public void theLoginPageShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isLoginLogoDisplayed(),
                "Login logo should be displayed after logout");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button should be displayed after logout");
        Assert.assertEquals(loginPage.getPageUrl(), BASE_URL,
                "URL should be the login page URL after logout");
    }

    @Then("the error message {string} should be displayed")
    public void theErrorMessageShouldBeDisplayed(String expectedError) {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message should be visible");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                "Error message text should match the expected value");
    }
}
