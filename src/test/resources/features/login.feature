@login
Feature: Login Flow
  As a user of SauceDemo
  I want to be able to log in and log out of the application
  So that I can securely access the product inventory

  Background:
    Given the user is on the login page

  @happy-path @UC-1
  Scenario: Successful login and logout with standard user
    When the user logs in as "standard_user" with password "secret_sauce"
    Then the inventory page should be displayed
    And the shopping cart icon should be visible
    When the user logs out
    Then the login page should be displayed

  @negative @UC-2
  Scenario: Login is rejected for locked-out user
    When the user attempts to log in as "locked_out_user" with password "secret_sauce"
    Then the error message "Epic sadface: Sorry, this user has been locked out." should be displayed

  @negative @UC-3
  Scenario: Login is rejected when username is empty
    When the user attempts to log in with an empty username and password "secret_sauce"
    Then the error message "Epic sadface: Username is required" should be displayed

  @negative @UC-4
  Scenario: Login is rejected when password is empty
    When the user attempts to log in as "standard_user" with an empty password
    Then the error message "Epic sadface: Password is required" should be displayed

  @negative @UC-5
  Scenario: Login is rejected for invalid credentials
    When the user attempts to log in as "invalid_user" with password "invalid_password"
    Then the error message "Epic sadface: Username and password do not match any user in this service" should be displayed
