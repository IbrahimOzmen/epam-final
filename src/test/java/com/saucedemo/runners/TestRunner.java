package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.saucedemo.steps", "com.saucedemo.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    private static final ThreadLocal<String> browserThreadLocal = new ThreadLocal<>();

    @BeforeClass(alwaysRun = true)
    @Parameters({"browser"})
    public void setUpBrowser(@Optional String browser) {
        if (browser != null) {
            browserThreadLocal.set(browser);
        }
    }

    public static String getBrowserForCurrentThread() {
        return browserThreadLocal.get();
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
