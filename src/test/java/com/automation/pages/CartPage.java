package com.automation.pages;

import com.automation.base.DriverFactory;
import com.automation.config.ConfigManager;
import com.automation.utils.SelfHealingElementFinder;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private static final By PRODUCT_NAME = By.cssSelector(".pg-prod-card .pg-prod-name");
    private static final By SUCCESS_ALERT = By.cssSelector("#alert .alert-success");
    private static final By OPTION_ERROR = By.cssSelector("#form-product .invalid-feedback.d-block");
    private static final By CART = By.id("shopping-cart");
    private static final By CART_ROWS = By.cssSelector("#output-cart tbody tr");
    private static final By REMOVE_BUTTON = By.cssSelector("#output-cart a[href*='cart.remove']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public CartPage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(ConfigManager.getInt("explicit.wait.seconds", 8)));
    }

    /** Opens a product from the home page and adds one item to the cart. */
    public boolean addProductToCartByNameFragment(String nameFragment) {
        return addProductToCart(nameFragment, 1);
    }

    /**
     * Opens a product from the home page and adds it to the cart.
     *
     * @return true if the site shows a success message, false if it shows a product option error
     */
    public boolean addProductToCart(String nameFragment, int quantity) {
        driver.get(findProductLink(nameFragment));

        WebElement quantityInput = SelfHealingElementFinder.find(driver, List.of(
                By.id("input-quantity"),
                By.cssSelector("#form-product input[name='quantity']")));
        quantityInput.clear();
        quantityInput.sendKeys(String.valueOf(quantity));

        WebElement addButton = SelfHealingElementFinder.find(driver, List.of(
                By.id("button-cart"),
                By.cssSelector("#form-product button[type='submit']")));
        click(addButton);

        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(SUCCESS_ALERT),
                ExpectedConditions.visibilityOfElementLocated(OPTION_ERROR)));
        return !driver.findElements(SUCCESS_ALERT).isEmpty();
    }

    public String waitForCartAlertText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SUCCESS_ALERT)).getText().trim();
    }

    public void openCartPage() {
        String home = ConfigManager.get("store.home.url");
        String base = home == null || home.isBlank()
                ? "https://ecommerce-playground.lambdatest.io/index.php"
                : home.split("\\?", 2)[0];
        driver.get(base + "?route=checkout/cart&language=en-gb");
        wait.until(ExpectedConditions.visibilityOfElementLocated(CART));
    }

    public void removeAllLinesFromCart() {
        openCartPage();
        for (int left = driver.findElements(CART_ROWS).size(); left > 0; left--) {
            int expected = left - 1;
            click(driver.findElement(REMOVE_BUTTON));
            wait.ignoring(StaleElementReferenceException.class)
                    .until(d -> d.findElements(CART_ROWS).size() == expected);
        }
    }

    public boolean isEmpty() {
        return driver.findElement(CART).getText().contains("Your shopping cart is empty!");
    }

    public boolean cartContains(String expectedText) {
        return driver.findElements(CART_ROWS).stream()
                .anyMatch(row -> row.getText().toLowerCase().contains(expectedText.toLowerCase()));
    }

    public int quantityOfFirstLine() {
        String value = driver.findElement(By.cssSelector("#output-cart input[name='quantity']"))
                .getDomProperty("value");
        return Integer.parseInt(value);
    }

    public String visibleBodyTextLower() {
        return driver.findElement(By.tagName("body")).getText().toLowerCase();
    }

    private String findProductLink(String nameFragment) {
        wait.until(ExpectedConditions.presenceOfElementLocated(PRODUCT_NAME));
        return driver.findElements(PRODUCT_NAME).stream()
                .filter(e -> e.getDomProperty("textContent").toLowerCase().contains(nameFragment.toLowerCase()))
                .map(e -> e.getDomProperty("href"))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Product is not on the home page: " + nameFragment));
    }

    private void click(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', behavior:'instant'});", element);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
}
