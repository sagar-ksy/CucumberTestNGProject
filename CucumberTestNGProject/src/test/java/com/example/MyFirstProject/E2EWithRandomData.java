
package com.example.MyFirstProject;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class E2EWithRandomData {

    private WebDriver driver;
    private WebDriverWait wait;

    // Product name
    private final String productName = "Sauce Labs Backpack";

    // ---------------- LOCATORS ----------------

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");

    private final By productLink = By.linkText(productName);

    private final By productDetailsName = By.xpath("//div[@data-test='inventory-item-name']");

    private final By productDetailsPrice = By.xpath("//div[@class='inventory_details_price']");

    private final By addToCartButton = By.id("add-to-cart");

    private final By shoppingCart = By.xpath("//a[@class='shopping_cart_link']");

    private final By cartProductName = By.xpath("//div[@class='inventory_item_name']");

    private final By cartProductPrice = By.xpath("//div[@class='inventory_item_price']");

    private final By checkoutButton = By.id("checkout");

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");

    private final By continueButton = By.id("continue");

    private final By overviewProductName = By.xpath("//div[@class='inventory_item_name']");

    private final By overviewProductPrice = By.xpath("//div[@class='inventory_item_price']");

    private final By finishButton = By.id("finish");

    private final By confirmationMessage = By.xpath("//h2[@class='complete-header']");


    // ---------------- BROWSER SETUP ----------------

    @BeforeMethod
    public void beforeTest() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        // Selenium Manager manages ChromeDriver automatically
        // with Selenium 4.6 or later.
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

        // Explicit wait: maximum wait of 10 seconds
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        System.out.println("Browser launched and navigated to SauceDemo");
    }


    // ---------------- END-TO-END TEST ----------------

    @Test
    public void verifyTheE2EFlowTest() {

        // LOGIN PAGE

        enterText(usernameField, "standard_user");
        enterText(passwordField, "secret_sauce");
        clickElement(loginButton);

        System.out.println("Login successful");


        // PRODUCT DETAILS PAGE

        clickElement(productLink);

        String actualProductName = getElementText(productDetailsName);

        String actualProductPrice = getElementText(productDetailsPrice);

        System.out.println("Selected product name: " + actualProductName);

        System.out.println("Selected product price: " + actualProductPrice);

        Assert.assertEquals(actualProductName,productName,"Product name is incorrect on product details page");


        // ADD PRODUCT TO CART

        clickElement(addToCartButton);

        clickElement(shoppingCart);


        // VERIFY CART PAGE

        String cartPageProductName = getElementText(cartProductName);

        String cartPageProductPrice = getElementText(cartProductPrice);

        System.out.println("Cart page product name: " + cartPageProductName);

        System.out.println("Cart page product price: " + cartPageProductPrice);

        Assert.assertEquals(cartPageProductName,actualProductName,"Product name does not match on cart page");

        Assert.assertEquals(cartPageProductPrice,actualProductPrice,"Product price does not match on cart page");


        // CHECKOUT USER DETAILS

        clickElement(checkoutButton);

        String firstName = RandomStringUtils.randomAlphabetic(5);

        String lastName = RandomStringUtils.randomAlphabetic(5);

        String postalCode = RandomStringUtils.randomNumeric(5);

        enterText(firstNameField, firstName);
        enterText(lastNameField, lastName);
        enterText(postalCodeField, postalCode);

        System.out.println("Checkout customer details entered");

        clickElement(continueButton);


        // CHECKOUT OVERVIEW PAGE

        String overviewPageProductName = getElementText(overviewProductName);

        String overviewPageProductPrice = getElementText(overviewProductPrice);

        System.out.println("Overview page product name: " + overviewPageProductName);

        System.out.println("Overview page product price: " + overviewPageProductPrice);

        Assert.assertEquals(overviewPageProductName,actualProductName,"Product name does not match on overview page");

        Assert.assertEquals(overviewPageProductPrice,actualProductPrice,"Product price does not match on overview page");


        // STEP 7: FINISH ORDER

        clickElement(finishButton);


        // STEP 8: VERIFY ORDER CONFIRMATION

        String orderCompletionText = getElementText(confirmationMessage);

        Assert.assertEquals(orderCompletionText,"Thank you for your order!","Order confirmation message is incorrect");

        System.out.println("Order completed successfully");
    }


    // ---------------- REUSABLE METHODS ----------------

    // Wait until an element is visible
    private WebElement waitForVisible(By locator) {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    // Wait until an element is clickable
    private void clickElement(By locator) {

        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }


    // Enter text after the element becomes visible
    private void enterText(By locator, String value) {

        WebElement element = waitForVisible(locator);

        element.clear();
        element.sendKeys(value);
    }


    // Read text after the element becomes visible
    private String getElementText(By locator) {

        return waitForVisible(locator).getText();
    }


    // ---------------- BROWSER CLEANUP ----------------

    @AfterMethod(alwaysRun = true)
    public void afterTest() {

        try {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed");
            }
        } finally {
            driver = null;
            wait = null;
        }
    }
}
