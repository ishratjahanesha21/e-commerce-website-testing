package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * CheckoutPage - Page Object for both checkout steps.
 *
 * Step One: Filling in personal info (name, postal code)
 * Step Two: Order summary before placing order
 */
public class CheckoutPage extends BasePage {

    // --- Step One locators ---
    private final By firstNameInput   = By.id("first-name");
    private final By lastNameInput    = By.id("last-name");
    private final By postalCodeInput  = By.id("postal-code");
    private final By continueButton   = By.id("continue");
    private final By errorMessage     = By.cssSelector("[data-test='error']");

    // --- Step Two locators ---
    private final By summaryTotal     = By.cssSelector(".summary_total_label");
    private final By finishButton     = By.id("finish");

    // --- Confirmation locators ---
    private final By confirmationHeader = By.cssSelector(".complete-header");
    private final By confirmationText   = By.cssSelector(".complete-text");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    /** Returns true if we're on step one of checkout */
    public boolean isOnStepOne() {
        return getCurrentUrl().contains("checkout-step-one");
    }

    /** Returns true if we're on step two (order summary) */
    public boolean isOnStepTwo() {
        return getCurrentUrl().contains("checkout-step-two");
    }

    /** Fills in all fields in checkout step one */
    public CheckoutPage fillPersonalInfo(String firstName, String lastName, String postalCode) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(postalCodeInput, postalCode);
        return this;
    }

    /** Clicks Continue to move to step two */
    public CheckoutPage clickContinue() {
        click(continueButton);
        return this;
    }

    /** Returns the error message if required fields are missing */
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    /** Returns true if an error is displayed */
    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    /** Returns the total price shown on the order summary */
    public String getOrderTotal() {
        return getText(summaryTotal);
    }

    /** Clicks Finish to place the order */
    public CheckoutPage clickFinish() {
        click(finishButton);
        return this;
    }

    /** Returns the confirmation header text (e.g. "Thank you for your order!") */
    public String getConfirmationHeader() {
        return getText(confirmationHeader);
    }

    /** Returns true if the order confirmation screen is shown */
    public boolean isOrderConfirmed() {
        return isDisplayed(confirmationHeader) && getCurrentUrl().contains("checkout-complete");
    }
}
