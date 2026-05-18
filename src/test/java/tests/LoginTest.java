package tests;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import utils.ConfigReader;

/**
 * LoginTest - Tests covering the login functionality.
 *
 * @Epic, @Feature, @Story → organize tests in the Allure report (like folders)
 * @Severity           → marks how critical each test is
 * @Description        → plain-English description shown in the report
 */
@Epic("E-Commerce Application")
@Feature("User Authentication")
public class LoginTest extends BaseTest {

    @Test(priority = 1)
    @Story("Valid login")
    @Severity(SeverityLevel.BLOCKER)
    @Description("Verify that a valid user can log in and reach the inventory page")
    public void testSuccessfulLogin() {
        InventoryPage inventoryPage = loginPage.loginAs(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );

        Assert.assertTrue(inventoryPage.isLoaded(),
                "Inventory page should load after successful login");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products",
                "Page title should be 'Products'");
    }

    @Test(priority = 2)
    @Story("Invalid login - wrong password")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that an error message appears when wrong password is entered")
    public void testLoginWithWrongPassword() {
        loginPage.enterUsername("standard_user")
                 .enterPassword("wrong_password")
                 .clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be visible");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"),
                "Error message text should mention credentials mismatch");
    }

    @Test(priority = 3)
    @Story("Invalid login - empty fields")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that submitting empty form shows a validation error")
    public void testLoginWithEmptyFields() {
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error should display when fields are empty");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"),
                "Error message should say username is required");
    }

    @Test(priority = 4)
    @Story("Invalid login - locked out user")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that a locked_out_user cannot log in and sees an appropriate message")
    public void testLockedOutUserCannotLogin() {
        loginPage.enterUsername("locked_out_user")
                 .enterPassword(ConfigReader.getPassword())
                 .clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error should be shown for locked out user");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Error message should mention account is locked");
    }

    @Test(priority = 5)
    @Story("Logout")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that a logged-in user can logout and is redirected to login page")
    public void testLogout() {
        InventoryPage inventoryPage = loginPage.loginAs(
                ConfigReader.getUsername(),
                ConfigReader.getPassword()
        );

        loginPage = inventoryPage.logout();

        Assert.assertTrue(loginPage.getCurrentUrl().contains("saucedemo.com"),
                "Should be redirected to login page after logout");
    }
}
