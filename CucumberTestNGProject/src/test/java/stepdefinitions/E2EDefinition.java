package stepdefinitions;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class E2EDefinition {

    private WebDriver driver;
    private WebDriverWait wait;

    private String productPrice;
    private String productName = "Sauce Labs Backpack";

    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    private By productLink = By.linkText(productName);
    private By productDetailsName =
            By.className("inventory_details_name");
    private By productDetailsPrice =
            By.className("inventory_details_price");
    private By addToCartButton = By.id("add-to-cart");
    private By removeButton = By.id("remove");

    private By shoppingCart = By.className("shopping_cart_link");
    private By cartProductName =
            By.cssSelector(".cart_item .inventory_item_name");
    private By cartProductPrice =
            By.cssSelector(".cart_item .inventory_item_price");

    private By checkoutButton = By.id("checkout");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");

    private By overviewProductName =
            By.cssSelector(".inventory_item_name");
    private By overviewProductPrice =
            By.cssSelector(".inventory_item_price");

    private By finishButton = By.id("finish");
    private By confirmationMessage =
            By.className("complete-header");

    // Open browser before each scenario
    @Before
    public void beforeTest() throws MalformedURLException {
        //ChromeOptions options = new ChromeOptions();
        //options.addArguments("--incognito");

       // driver = new ChromeDriver(options);
        driver = new RemoteWebDriver(new URL("http://192.168.1.53:4444"), new ChromeOptions());
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");

        waitForVisible(usernameField);
    }

    // Login page
    @Given("the user is on the SauceDemo login page")
    public void userIsOnLoginPage() {
        waitForVisible(usernameField);
        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"));
    }

    @When("the user enters username {string}")
    public void enterUsername(String username) {
        enterText(usernameField, username);
    }

    @When("the user enters password {string}")
    public void enterPassword(String password) {
        enterText(passwordField, password);
    }

    @When("the user clicks the login button")
    public void clickLogin() {
        clickElement(loginButton);
    }

    @Then("the inventory page should be displayed")
    public void verifyInventoryPage() {
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        waitForVisible(By.className("inventory_list"));
    }

    // Product details
    @When("the user selects the product {string}")
    public void selectProduct(String name) {
        clickElement(By.linkText(name));
        waitForVisible(productDetailsName);
    }

    @Then("the product details page should be displayed")
    public void verifyProductDetailsPage() {
        waitForVisible(productDetailsName);
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory-item.html"));
    }

    @Then("the product name should be {string}")
    public void verifyProductName(String expectedName) {
        Assert.assertEquals(
                getElementText(productDetailsName), expectedName);
    }

    @Then("the product price should be displayed")
    public void verifyProductPrice() {
        productPrice = getElementText(productDetailsPrice);
        Assert.assertFalse(productPrice.isEmpty());
        Assert.assertTrue(productPrice.matches("\\$\\d+\\.\\d{2}"));
    }

    // Add to cart
    @When("the user clicks the Add to Cart button")
    public void addToCart() {
        productPrice = getElementText(productDetailsPrice);
        clickElement(addToCartButton);
    }

    @Then("the product should be added to the shopping cart")
    public void verifyProductAdded() {
        waitForVisible(removeButton);
        Assert.assertEquals(
                getElementText(By.className("shopping_cart_badge")), "1");
    }

    // Shopping cart
    @When("the user opens the shopping cart")
    public void openCart() {
        clickElement(shoppingCart);
        waitForVisible(cartProductName);
    }

    @Then("the cart product name should be {string}")
    public void verifyCartProductName(String expectedName) {
        Assert.assertEquals(getElementText(cartProductName), expectedName);
    }

    @Then("the cart product price should match the product details price")
    public void verifyCartProductPrice() {
        Assert.assertEquals(getElementText(cartProductPrice), productPrice);
    }

    // Checkout
    @When("the user clicks the Checkout button")
    public void clickCheckout() {
        clickElement(checkoutButton);
        waitForVisible(firstNameField);
    }

    @When("the user enters a random first name")
    public void enterRandomFirstName() {
        enterText(firstNameField, RandomStringUtils.randomAlphabetic(5));
    }

    @When("the user enters a random last name")
    public void enterRandomLastName() {
        enterText(lastNameField, RandomStringUtils.randomAlphabetic(5));
    }

    @When("the user enters a random postal code")
    public void enterRandomPostalCode() {
        enterText(postalCodeField, RandomStringUtils.randomNumeric(5));
    }

    @When("the user clicks the Continue button")
    public void clickContinue() {
        clickElement(continueButton);
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));
    }

    @Then("the checkout overview page should be displayed")
    public void verifyCheckoutOverview() {
        waitForVisible(overviewProductName);
    }

    @Then("the overview product name should be {string}")
    public void verifyOverviewProductName(String expectedName) {
        Assert.assertEquals(
                getElementText(overviewProductName), expectedName);
    }

    @Then("the overview product price should match the product details price")
    public void verifyOverviewProductPrice() {
        Assert.assertEquals(getElementText(overviewProductPrice), productPrice);
    }

    @When("the user reviews the checkout overview")
    public void reviewCheckoutOverview() {
        waitForVisible(overviewProductName);
    }

    @When("the user clicks the Finish button")
    public void clickFinish() {
        clickElement(finishButton);
    }

    @Then("the order confirmation message should be {string}")
    public void verifyOrderConfirmation(String expectedMessage) {
        wait.until(ExpectedConditions.urlContains("checkout-complete.html"));
        Assert.assertEquals(
                getElementText(confirmationMessage), expectedMessage);
    }

    // Reusable Selenium methods
    private WebElement waitForVisible(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    private void clickElement(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void enterText(By locator, String value) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(value);
    }

    private String getElementText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    // Close browser after each scenario
    @After
    public void afterTest() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
                wait = null;
            }
        }
    }
}