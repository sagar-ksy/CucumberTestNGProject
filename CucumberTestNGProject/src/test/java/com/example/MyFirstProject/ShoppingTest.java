package com.example.MyFirstProject;

import org.testng.Assert;
import org.testng.annotations.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShoppingTest {

    WebDriver driver;

    // Pause so we can clearly see browser actions
    public void pause(int milliseconds) throws InterruptedException {
        Thread.sleep(milliseconds);
    }

    // ---------------- BEFORE SUITE ----------------

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("========== BEFORE SUITE ==========");
        System.out.println("Starting complete shopping test suite");
    }

    // ---------------- BEFORE TEST ----------------

    @BeforeTest
    public void beforeTest() {
        System.out.println("========== BEFORE TEST ==========");
        System.out.println("Preparing shopping tests");
    }

    // ---------------- BEFORE CLASS ----------------

    @BeforeClass
    public void beforeClass() {
        System.out.println("========== BEFORE CLASS ==========");
        System.out.println("Preparing ShoppingTest class");
    }

    // ---------------- BEFORE METHOD ----------------

    @BeforeMethod
    public void setUp() throws InterruptedException {

        System.out.println("========== BEFORE METHOD ==========");
        System.out.println("Opening Chrome browser");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        pause(2000);

        System.out.println("Opening SauceDemo website");

        driver.get("https://www.saucedemo.com/");

        pause(3000);
    }

    // =================================================
    // TEST 1 : LOGIN
    // =================================================

    @Test
    public void verifyLogin() throws InterruptedException {

        System.out.println("========== TEST 1 : LOGIN ==========");

        System.out.println("Entering username");

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        pause(1500);

        System.out.println("Entering password");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        pause(1500);

        System.out.println("Clicking Login button");

        driver.findElement(By.id("login-button"))
              .click();

        pause(3000);

        System.out.println("Checking login result");

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
            actualUrl.contains("inventory"),
            "Login failed"
        );

        System.out.println("LOGIN TEST PASSED");

        pause(2000);
    }

    // =================================================
    // TEST 2 : ADD TO CART
    // =================================================

    @Test
    public void verifyAddToCart() throws InterruptedException {

        System.out.println("========== TEST 2 : ADD TO CART ==========");

        System.out.println("Entering username");

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        pause(1500);

        System.out.println("Entering password");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        pause(1500);

        System.out.println("Clicking Login");

        driver.findElement(By.id("login-button"))
              .click();

        pause(3000);

        System.out.println("Adding Backpack to cart");

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        pause(3000);

        System.out.println("Checking cart count");

        WebElement cartBadge =
            driver.findElement(
                By.className("shopping_cart_badge")
            );

        Assert.assertEquals(
            cartBadge.getText(),
            "1",
            "Cart count is incorrect"
        );

        System.out.println("ADD TO CART TEST PASSED");

        pause(2000);
    }

    // ---------------- AFTER METHOD ----------------

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws InterruptedException {

        System.out.println("========== AFTER METHOD ==========");

        System.out.println("Waiting before closing browser");

        pause(2000);

        if (driver != null) {

            System.out.println("Closing Chrome browser");

            driver.quit();
        }
    }

    // ---------------- AFTER CLASS ----------------

    @AfterClass
    public void afterClass() {

        System.out.println("========== AFTER CLASS ==========");
        System.out.println("ShoppingTest class completed");
    }

    // ---------------- AFTER TEST ----------------

    @AfterTest
    public void afterTest() {

        System.out.println("========== AFTER TEST ==========");
        System.out.println("Shopping tests completed");
    }

    // ---------------- AFTER SUITE ----------------

    @AfterSuite
    public void afterSuite() {

        System.out.println("========== AFTER SUITE ==========");
        System.out.println("Complete test suite finished");
    }
}