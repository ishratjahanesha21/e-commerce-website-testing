package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CartPage - Page Object for the shopping cart page.
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    // --- Locators ---
    private final By cartItems        = By.cssSelector(".cart_item");
    private final By cartItemNames    = By.cssSelector(".inventory_item_name");
    private final By checkoutButton   = By.id("checkout");
    private final By continueShopBtn  = By.id("continue-shopping");
    private final By pageTitle        = By.cssSelector(".title");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    /** Returns true if the cart page loaded */
    public boolean isLoaded() {
        return isDisplayed(pageTitle) && getCurrentUrl().contains("cart");
    }

    /** Returns names of all items currently in the cart */
    public List<String> getCartItemNames() {
        List<WebElement> elements = driver.findElements(cartItemNames);
        return elements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    /** Returns how many items are in the cart */
    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    /** Returns true if a specific product is in the cart */
    public boolean isProductInCart(String productName) {
        return getCartItemNames().contains(productName);
    }

    /** Clicks Checkout to proceed to checkout form */
    public CheckoutPage clickCheckout() {
        click(checkoutButton);
        return new CheckoutPage(driver);
    }

    /** Goes back to product listing */
    public InventoryPage continueShopping() {
        click(continueShopBtn);
        return new InventoryPage(driver);
    }
}
