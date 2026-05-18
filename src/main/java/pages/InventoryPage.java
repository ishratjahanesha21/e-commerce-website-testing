package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

/**
 * InventoryPage - Page Object for the products listing page.
 * URL: https://www.saucedemo.com/inventory.html
 */
public class InventoryPage extends BasePage {

    // --- Locators ---
    private final By pageTitle        = By.cssSelector(".title");
    private final By productNames     = By.cssSelector(".inventory_item_name");
    private final By productPrices    = By.cssSelector(".inventory_item_price");
    private final By sortDropdown     = By.cssSelector("[data-test='product-sort-container']");
    private final By cartIcon         = By.cssSelector(".shopping_cart_link");
    private final By cartBadge        = By.cssSelector(".shopping_cart_badge");
    private final By burgerMenu       = By.id("react-burger-menu-btn");
    private final By logoutLink       = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /** Returns true if the product listing page loaded correctly */
    public boolean isLoaded() {
        return isDisplayed(pageTitle) && getCurrentUrl().contains("inventory");
    }

    /** Returns the page header title text */
    public String getPageTitle() {
        return getText(pageTitle);
    }

    /** Returns a list of all visible product names */
    public List<String> getProductNames() {
        List<WebElement> elements = driver.findElements(productNames);
        return elements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    /** Returns the number of products displayed */
    public int getProductCount() {
        return driver.findElements(productNames).size();
    }

    /**
     * Adds a product to the cart by its name.
     * Converts "Sauce Labs Backpack" → button id "add-to-cart-sauce-labs-backpack"
     */
    public InventoryPage addToCartByName(String productName) {
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        click(By.id(buttonId));
        return this;
    }

    /** Sorts products using the dropdown. Options: "az", "za", "lohi", "hilo" */
    public InventoryPage sortBy(String option) {
        Select select = new Select(driver.findElement(sortDropdown));
        select.selectByValue(option);
        return this;
    }

    /** Returns the number shown on the cart icon (how many items added) */
    public int getCartCount() {
        try {
            return Integer.parseInt(getText(cartBadge));
        } catch (Exception e) {
            return 0;
        }
    }

    /** Clicks the cart icon to go to the cart page */
    public CartPage goToCart() {
        click(cartIcon);
        return new CartPage(driver);
    }

    /** Logs out via the burger menu */
    public LoginPage logout() {
        click(burgerMenu);
        click(logoutLink);
        return new LoginPage(driver);
    }
}
