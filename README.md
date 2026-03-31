# SauceDemo Test Automation Framework

A Selenium WebDriver test automation framework using **Cucumber BDD** for testing the login flow of [SauceDemo](https://www.saucedemo.com).

## Features

- **Cucumber BDD** with Gherkin feature files (Given-When-Then)
- **Page Object Model (POM)** design pattern
- **Cross-browser testing** (Chrome and Edge in parallel)
- **TestNG** as the Cucumber runner with parallel suite execution
- **Allure Reports** with Cucumber integration and failure screenshots
- **Log4j2 Logging** with console and rolling file appenders

## Project Structure

```
epam-final-project/
├── pom.xml
├── README.md
├── src/
│   ├── main/java/com/saucedemo/
│   │   ├── config/
│   │   │   └── ConfigManager.java          # Configuration management
│   │   ├── driver/
│   │   │   └── DriverManager.java          # WebDriver manager (ThreadLocal)
│   │   ├── locators/
│   │   │   └── Locators.java               # Centralized page locators
│   │   └── pages/
│   │       ├── BasePage.java               # Base page with common methods
│   │       ├── LoginPage.java              # Login page object
│   │       └── InventoryPage.java          # Inventory page object
│   └── test/
│       ├── java/com/saucedemo/
│       │   ├── hooks/
│       │   │   └── CucumberHooks.java      # Before/After scenario hooks
│       │   ├── runners/
│       │   │   └── TestRunner.java         # Cucumber-TestNG runner
│       │   └── steps/
│       │       └── LoginSteps.java         # Step definitions
│       └── resources/
│           ├── features/
│           │   └── login.feature           # Gherkin scenarios
│           ├── config.properties           # Test configuration
│           ├── log4j2.xml                  # Logging configuration
│           ├── testng.xml                  # TestNG suite (cross-browser parallel)
│           └── testng-single.xml           # TestNG suite (single browser)
```

## Prerequisites

- **Java JDK 11** or higher
- **Maven 3.6** or higher
- **Chrome browser** installed
- **Microsoft Edge browser** installed (optional, for cross-browser)

## Test Scenarios (BDD)

All scenarios are defined in `src/test/resources/features/login.feature`:

| Scenario | Given | When | Then |
|----------|-------|------|------|
| UC-1: Happy path | User is on login page | Logs in as standard_user, then logs out | Inventory page displayed; login page after logout |
| UC-2: Locked out | User is on login page | Attempts login as locked_out_user | Error: "Sorry, this user has been locked out" |
| UC-3: Empty username | User is on login page | Submits with empty username | Error: "Username is required" |
| UC-4: Empty password | User is on login page | Submits with empty password | Error: "Password is required" |
| UC-5: Invalid creds | User is on login page | Attempts login with invalid credentials | Error: "Username and password do not match" |

## Configuration

Edit `src/test/resources/config.properties`:

```properties
base.url=https://www.saucedemo.com
explicit.wait.timeout=10
page.load.timeout=30
default.browser=chrome
headless.mode=false
```

All properties can be overridden via system properties (`-Dkey=value`).

## Running Tests

### Run all tests (Chrome + Edge in parallel)

```bash
mvn clean test
```

### Run with a single browser

```bash
mvn clean test -Dbrowser=chrome
mvn clean test -Dbrowser=edge
```

### Run in headless mode

```bash
mvn clean test -Dheadless.mode=true
```

### Run specific scenarios by tag

```bash
mvn clean test -Dcucumber.filter.tags="@happy-path"
mvn clean test -Dcucumber.filter.tags="@negative"
mvn clean test -Dcucumber.filter.tags="@UC-1"
```

## Generating Allure Reports

```bash
# Run tests then serve the report
mvn clean test
mvn allure:serve
```

Or generate without serving:

```bash
mvn allure:report
# Report at: target/site/allure-maven-plugin/
```

## Logging

**Log4j2** with three appenders:

- **Console**: INFO level and above
- **File**: `target/logs/test-automation.log` (all levels, rolling 10MB)
- **Test Execution**: `target/logs/test-execution.log` (dedicated test logs)

## Design Patterns

| Pattern | Implementation |
|---------|---------------|
| **Page Object Model** | `BasePage`, `LoginPage`, `InventoryPage` |
| **BDD (Cucumber)** | Gherkin feature files with step definitions and hooks |

## Technologies

| Technology | Version | Purpose |
|------------|---------|---------|
| Selenium WebDriver | 4.18.1 | Browser automation |
| Cucumber | 7.15.0 | BDD framework |
| TestNG | 7.9.0 | Test runner |
| WebDriverManager | 5.7.0 | Automatic driver management |
| Allure Cucumber | 2.25.0 | Test reporting |
| Log4j2 | 2.23.0 | Logging framework |
| Java | 11+ | Programming language |
| Maven | 3.x | Build tool |
