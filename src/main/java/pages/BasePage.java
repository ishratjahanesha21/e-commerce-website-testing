package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * BasePage - Parent class for all Page Objects.
 *
 * Page Object Model (POM): Each web page has its own class that contains:
 *   - The web element locators (By.id, By.xpath, etc.)
 *   - Methods that represent user actions on that page
 *
 * This avoids duplicating Selenium code and makes tests readable.
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Waits for element to be visible, then clicks it */
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Clears any existing text, then types the given value */
    protected void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    /** Returns the visible text of an element */
    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    /** Returns true if the element is present and visible on the page */
    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns the current page URL */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /** Returns the page title */
    public String getTitle() {
        return driver.getTitle();
    }
}
