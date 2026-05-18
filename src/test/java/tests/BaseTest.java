package tests;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utils.ConfigReader;
import utils.DriverManager;

/**
 * BaseTest - Parent class for all test classes.
 *
 * @BeforeMethod: runs before every test → launches browser, opens the app
 * @AfterMethod:  runs after every test  → takes screenshot if failed, closes browser
 *
 * All test classes extend this to avoid repeating setup/teardown code.
 */
public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.initDriver(
                ConfigReader.getBrowser(),
                ConfigReader.isHeadless()
        );
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        loginPage.open(ConfigReader.getBaseUrl());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // If test failed, attach a screenshot to the Allure report
        if (result.getStatus() == ITestResult.FAILURE) {
            takeScreenshot(result.getName());
        }
        DriverManager.quitDriver();
    }

    /**
     * Captures a screenshot and attaches it to the Allure report.
     * The @Attachment annotation tells Allure to embed this as an image.
     */
    @Attachment(value = "Screenshot - {testName}", type = "image/png")
    private byte[] takeScreenshot(String testName) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
