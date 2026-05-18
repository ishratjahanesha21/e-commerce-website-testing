package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import utils.ConfigReader;

@Epic("E-Commerce Application")
@Feature("Checkout Process")
public class CheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod
    public void loginAndAddItem() {
        inventoryPage = loginPage.loginAs(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );
        addProductToCart("Sauce Labs Backpack");
    }

    @Step("Add product '{productName}' to cart")
    private void addProductToCart(String productName) {
        inventoryPage.addToCartByName(productName);
    }

    @Test(priority = 1)
    @Story("Cart verification")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that the added product appears correctly in the cart")
    public void testProductAppearsInCart() {
        CartPage cartPage = inventoryPage.goToCart();

        Assert.assertTrue(cartPage.isLoaded(), "Cart page should load");
        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart should have exactly 1 item");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"),
                "Sauce Labs Backpack should appear in the cart");
    }

    @Test(priority = 2)
    @Story("Checkout step one")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that checkout step one accepts valid personal info and proceeds")
    public void testCheckoutStepOneWithValidInfo() {
        CartPage cartPage = inventoryPage.goToCart();
        CheckoutPage checkoutPage = cartPage.clickCheckout();

        Assert.assertTrue(checkoutPage.isOnStepOne(),
                "Should be on checkout step one");

        checkoutPage.fillPersonalInfo("Rahim", "Uddin", "1207")
                    .clickContinue();

        Assert.assertTrue(checkoutPage.isOnStepTwo(),
                "Should proceed to step two after valid info");
    }

    @Test(priority = 3)
    @Story("Checkout step one")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that checkout step one shows an error when first name is missing")
    public void testCheckoutStepOneRequiresFirstName() {
        CartPage cartPage = inventoryPage.goToCart();
        CheckoutPage checkoutPage = cartPage.clickCheckout();

        // Leave first name empty
        checkoutPage.fillPersonalInfo("", "Uddin", "1207")
                    .clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
                "Error should appear when first name is missing");
        Assert.assertTrue(checkoutPage.getErrorMessage().contains("First Name is required"),
                "Error should mention First Name");
    }

    @Test(priority = 4)
    @Story("End-to-end order")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Full E2E test: login → add to cart → checkout → confirm order")
    public void testCompleteCheckoutFlow() {
        // Step 1: Go to cart
        CartPage cartPage = inventoryPage.goToCart();
        Assert.assertTrue(cartPage.isLoaded(), "Cart page should load");

        // Step 2: Proceed to checkout
        CheckoutPage checkoutPage = cartPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isOnStepOne(), "Should be on step one");

        // Step 3: Fill personal details
        checkoutPage.fillPersonalInfo("Karim", "Hossain", "1216")
                    .clickContinue();
        Assert.assertTrue(checkoutPage.isOnStepTwo(), "Should move to step two");

        // Step 4: Verify order total is shown
        String total = checkoutPage.getOrderTotal();
        Assert.assertNotNull(total, "Order total should be displayed");
        Assert.assertTrue(total.contains("Total:"), "Total label should be present");

        // Step 5: Place the order
        checkoutPage.clickFinish();

        // Step 6: Verify confirmation
        Assert.assertTrue(checkoutPage.isOrderConfirmed(),
                "Order confirmation page should appear");
        Assert.assertEquals(checkoutPage.getConfirmationHeader(), "Thank you for your order!",
                "Confirmation message should say 'Thank you for your order!'");
    }
}
