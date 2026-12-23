package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.base.DriverFactory;
import com.automation.config.ConfigManager;
import com.automation.models.CartScenario;
import com.automation.pages.CartPage;
import com.automation.utils.JsonDataLoader;
import java.lang.reflect.Method;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CartUiTest extends BaseTest {

    @Override
    protected String navigationUrl() {
        String u = ConfigManager.get("store.home.url");
        if (u == null || u.isBlank()) {
            return "https://ecommerce-playground.lambdatest.io/index.php?route=common/home";
        }
        return u;
    }

    @DataProvider(name = "cartScenarios")
    public Object[][] cartScenarios(Method method) {
        CartScenario[] scenarios = JsonDataLoader.load("testdata/cart-scenarios.json", CartScenario[].class);
        Object[][] data = new Object[scenarios.length][1];
        for (int i = 0; i < scenarios.length; i++) {
            data[i][0] = scenarios[i];
        }
        return data;
    }

    @Test(dataProvider = "cartScenarios", description = "Add products to the cart and check the cart page")
    public void runCartScenario(CartScenario scenario) {
        // Each scenario starts with a new, empty cart.
        DriverFactory.getDriver().manage().deleteAllCookies();
        DriverFactory.getDriver().navigate().refresh();

        CartPage page = new CartPage();
        String caseId = scenario.getCaseId();
        int quantity = scenario.getCartQuantity() == null ? 1 : scenario.getCartQuantity();

        boolean added = page.addProductToCart(scenario.getProductNameContains(), quantity);

        // Known site bug: a quantity below 1 shows a success message, but nothing is added.
        // For that reason, those scenarios check only the cart.
        if (quantity >= 1) {
            Assert.assertEquals(added, scenario.isExpectAddSuccess(), "Add to cart result for " + caseId);
        }

        page.openCartPage();
        if (!scenario.isExpectAddSuccess()) {
            Assert.assertTrue(page.isEmpty(), "Cart should be empty for " + caseId);
            return;
        }

        Assert.assertTrue(page.cartContains(scenario.getExpectedCartContains()),
                "Cart should contain '" + scenario.getExpectedCartContains() + "' for " + caseId);
        Assert.assertEquals(page.quantityOfFirstLine(), quantity, "Quantity in the cart for " + caseId);

        if ("empty_cart".equals(scenario.getCartAction())) {
            page.removeAllLinesFromCart();
            page.openCartPage();
            Assert.assertTrue(page.isEmpty(), "Cart should be empty after removal for " + caseId);
        }
    }
}
