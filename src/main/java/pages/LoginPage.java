package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage - Page Object for the SauceDemo login screen.
 * URL: https://www.saucedemo.com
 */
public class LoginPage extends BasePage {

    // --- Locators (the "map" of elements on the page) ---
    private final By usernameInput   = By.id("user-name");
    private final By passwordInput   = By.id("password");
    private final By loginButton     = By.id("login-button");
    private final By errorMessage    = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /** Navigates to the SauceDemo login page */
    public LoginPage open(String url) {
        driver.get(url);
        return this;
    }

    /** Types username into the username field */
    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    /** Types password into the password field */
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    /** Clicks the Login button */
    public InventoryPage clickLogin() {
        click(loginButton);
        return new InventoryPage(driver);
    }

    /**
     * Full login flow in one method.
     * Returns InventoryPage (the page you land on after login).
     */
    public InventoryPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

    /** Returns the error message text when login fails */
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    /** Returns true if the error message is visible */
    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
