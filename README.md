# E-Commerce Automation Suite

A **Selenium + Java** automation framework for the [SauceDemo](https://www.saucedemo.com) e-commerce web application, built using the **Page Object Model (POM)** design pattern.

---

## Tech Stack

| Tool | Purpose |
|------|---------|
| Java 11 | Programming language |
| Selenium WebDriver 4 | Browser automation |
| TestNG | Test execution & assertions |
| WebDriverManager | Auto-manages browser drivers |
| Allure Reports | Beautiful HTML test reports |
| Maven | Build & dependency management |
| Page Object Model | Design pattern for maintainability |

---

## Project Structure

```
ecommerce-automation/
├── src/
│   ├── main/java/
│   │   ├── pages/
│   │   │   ├── BasePage.java        # Common Selenium actions (click, type, getText)
│   │   │   ├── LoginPage.java       # Login screen interactions
│   │   │   ├── InventoryPage.java   # Product listing interactions
│   │   │   ├── CartPage.java        # Shopping cart interactions
│   │   │   └── CheckoutPage.java    # Checkout form interactions
│   │   └── utils/
│   │       ├── DriverManager.java   # Browser setup & teardown (ThreadLocal)
│   │       └── ConfigReader.java    # Reads config.properties
│   └── test/java/
│       └── tests/
│           ├── BaseTest.java        # @BeforeMethod / @AfterMethod (setup/teardown)
│           ├── LoginTest.java       # 5 login test cases
│           ├── InventoryTest.java   # 6 product listing test cases
│           └── CheckoutTest.java    # 4 checkout & E2E test cases
├── src/test/resources/
│   ├── testng.xml                   # Test suite configuration
│   └── config.properties           # URLs, credentials, browser settings
└── pom.xml                          # Maven dependencies
```

---

## Test Coverage (15 Test Cases)

### Login Tests (5 cases)
- ✅ Successful login with valid credentials
- ✅ Login with wrong password shows error
- ✅ Login with empty fields shows validation error
- ✅ Locked-out user cannot login
- ✅ User can logout successfully

### Inventory Tests (6 cases)
- ✅ Correct number of products displayed (6)
- ✅ Product names are displayed correctly
- ✅ Adding single item updates cart count
- ✅ Adding multiple items updates cart count
- ✅ Sort products A-Z
- ✅ Sort products Z-A

### Checkout Tests (4 cases)
- ✅ Added product appears in cart
- ✅ Checkout step one accepts valid info
- ✅ Checkout step one validates required fields
- ✅ **End-to-end flow**: login → add to cart → checkout → order confirmed

---

## How to Run

### Prerequisites
- Java 11+ installed
- Maven installed
- Chrome browser installed (WebDriverManager handles the driver automatically)

### Run all tests
```bash
mvn test
```

### Run a specific test class
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=CheckoutTest
```

### Run in headless mode (no browser window — for CI/CD)
```bash
mvn test -Dheadless=true
```

### Generate Allure Report
```bash
mvn allure:serve
```
This opens a beautiful interactive report in your browser.

---

## Key Concepts Demonstrated

- **Page Object Model (POM)** — Each page is a separate class; tests are decoupled from UI code
- **ThreadLocal WebDriver** — Safe for parallel test execution
- **WebDriverWait (Explicit Waits)** — No hardcoded `Thread.sleep()` calls
- **Allure Annotations** — `@Epic`, `@Feature`, `@Story`, `@Step` for structured reporting
- **Screenshot on Failure** — Auto-captured and embedded in Allure report
- **Config-driven** — All URLs/credentials in `config.properties`, not hardcoded
- **TestNG Annotations** — `@BeforeMethod`, `@AfterMethod`, `@Test` with priorities

---

## Author

Built as a portfolio project demonstrating SQA automation skills for the Synesis IT PLC SQA Engineer (Automation) role.
# e-commerce-website-testing
