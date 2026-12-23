package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.base.DriverFactory;
import com.automation.models.LoginScenario;
import com.automation.pages.LoginPage;
import com.automation.utils.JsonDataLoader;
import java.lang.reflect.Method;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginUiTest extends BaseTest {

    @DataProvider(name = "loginScenarios")
    public Object[][] loginScenarios(Method method) {
        LoginScenario[] scenarios = JsonDataLoader.load("testdata/login-scenarios.json", LoginScenario[].class);
        Object[][] data = new Object[scenarios.length][1];
        for (int i = 0; i < scenarios.length; i++) {
            data[i][0] = scenarios[i];
        }
        return data;
    }

    @Test(dataProvider = "loginScenarios", description = "Data-driven login scenarios")
    public void runLoginScenario(LoginScenario scenario) {
        Assert.assertTrue(
                DriverFactory.getDriver().getTitle().contains("Account Login")
                        || DriverFactory.getDriver().getCurrentUrl().contains("route=account/login"),
                "Login page title validation failed.");

        LoginPage loginPage = new LoginPage();
        // A unique address avoids the site's limit on failed logins per email.
        String email = scenario.getEmail().replace("${unique}", Long.toString(System.nanoTime(), 36));
        loginPage.login(email, scenario.getPassword());

        String warning = loginPage.getWarningMessage();
        Assert.assertTrue(
                warning.contains(scenario.getExpectedWarningContains()),
                "Warning for " + scenario.getCaseId() + " was [" + warning + "]");
        Assert.assertTrue(
                DriverFactory.getDriver().getCurrentUrl().contains("route=account/login"),
                "User should stay on the login page for " + scenario.getCaseId());
    }
}
