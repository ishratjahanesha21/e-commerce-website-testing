package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * DriverManager - Manages WebDriver lifecycle using ThreadLocal for parallel execution.
 * Uses WebDriverManager to automatically download and configure browser drivers.
 */
public class DriverManager {

    // ThreadLocal ensures each test thread gets its own driver instance (parallel-safe)
    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    private DriverManager() {
        // Utility class — prevent instantiation
    }

    /**
     * Initializes and returns a WebDriver instance.
     * @param browser "chrome" or "firefox"
     * @param headless true to run without opening a browser window (useful for CI/CD)
     */
    public static WebDriver initDriver(String browser, boolean headless) {
        WebDriver driver;

        if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            // Default: Chrome
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--disable-notifications");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            driver = new ChromeDriver(options);
        }

        driverThread.set(driver);
        return driver;
    }

    /**
     * Returns the current thread's WebDriver instance.
     */
    public static WebDriver getDriver() {
        return driverThread.get();
    }

    /**
     * Quits the browser and removes the driver from the thread.
     */
    public static void quitDriver() {
        if (driverThread.get() != null) {
            driverThread.get().quit();
            driverThread.remove();
        }
    }
}
