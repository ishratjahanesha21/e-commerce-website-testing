package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import utils.ConfigReader;

import java.util.List;

@Epic("E-Commerce Application")
@Feature("Product Inventory")
public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void login() {
        // Log in before each inventory test
        inventoryPage = loginPage.loginAs(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );
    }

    @Test(priority = 1)
    @Story("Product listing")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that exactly 6 products are displayed on the inventory page")
    public void testProductCountIsCorrect() {
        int count = inventoryPage.getProductCount();
        Assert.assertEquals(count, 6,
                "Inventory page should display exactly 6 products");
    }

    @Test(priority = 2)
    @Story("Product listing")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that the Sauce Labs Backpack is listed among products")
    public void testProductNamesAreDisplayed() {
        List<String> productNames = inventoryPage.getProductNames();
        Assert.assertFalse(productNames.isEmpty(), "Product list should not be empty");
        Assert.assertTrue(productNames.contains("Sauce Labs Backpack"),
                "Sauce Labs Backpack should be in the product list");
    }

    @Test(priority = 3)
    @Story("Add to cart")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that adding a product to cart updates the cart badge count")
    public void testAddSingleItemToCart() {
        inventoryPage.addToCartByName("Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.getCartCount(), 1,
                "Cart badge should show 1 after adding one item");
    }

    @Test(priority = 4)
    @Story("Add to cart")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that adding multiple products updates the cart count correctly")
    public void testAddMultipleItemsToCart() {
        inventoryPage.addToCartByName("Sauce Labs Backpack");
        inventoryPage.addToCartByName("Sauce Labs Bike Light");
        inventoryPage.addToCartByName("Sauce Labs Bolt T-Shirt");

        Assert.assertEquals(inventoryPage.getCartCount(), 3,
                "Cart badge should show 3 after adding three items");
    }

    @Test(priority = 5)
    @Story("Product sorting")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that products can be sorted A to Z correctly")
    public void testSortProductsAtoZ() {
        inventoryPage.sortBy("az");
        List<String> names = inventoryPage.getProductNames();

        // Check that the first product alphabetically comes before the last
        Assert.assertTrue(names.get(0).compareTo(names.get(names.size() - 1)) <= 0,
                "First product should come before last alphabetically when sorted A-Z");
    }

    @Test(priority = 6)
    @Story("Product sorting")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that products can be sorted Z to A correctly")
    public void testSortProductsZtoA() {
        inventoryPage.sortBy("za");
        List<String> names = inventoryPage.getProductNames();

        Assert.assertTrue(names.get(0).compareTo(names.get(names.size() - 1)) >= 0,
                "First product should come after last alphabetically when sorted Z-A");
    }
}
