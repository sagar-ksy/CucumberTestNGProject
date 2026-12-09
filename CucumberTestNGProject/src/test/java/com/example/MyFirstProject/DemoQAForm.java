package com.example.MyFirstProject;

import org.openqa.selenium.By.ById;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;

import java.awt.Desktop.Action;
import java.io.Closeable;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import javax.swing.plaf.ScrollBarUI;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoQAForm {
	// initializing the WebWElements
	WebElement firstName;
	WebElement lastName;
	WebElement email;
	List<WebElement> gender;
	WebElement mobile;
	WebElement dob;
	WebElement subject; 
	WebElement sports;
	WebElement music;
	WebElement address;
	WebElement state;
	WebElement city;
	WebElement submit;
	
	WebDriver driver = new ChromeDriver();
	@BeforeClass
	public void openWebSite() {
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void submitFormElements() {
		firstName = driver.findElement(By.id("firstName"));
		lastName = driver.findElement(By.xpath("//input[@placeholder=\"Last Name\"]"));
		email = driver.findElement(By.id("userEmail"));
		gender = driver.findElements(By.xpath("//input[@name=\"gender\"]"));
		mobile = driver.findElement(By.xpath("//input[@placeholder=\"Mobile Number\"]"));
		dob = driver.findElement(By.id("dateOfBirthInput"));
		subject = driver.findElement(By.className("subjects-auto-complete__input"));
	    sports= driver.findElement(By.xpath("//label[normalize-space()='Sports']/preceding-sibling::input"));
		music = driver.findElement(By.xpath("//label[normalize-space()='Music']/preceding-sibling::input"));
		address = driver.findElement(By.id("currentAddress"));
		state = driver.findElement(By.xpath("//div[text()='Select State']/following-sibling::div/input"));
		city = driver.findElement(By.xpath("//div[text()='Select City']/following-sibling::div/input"));
		submit = driver.findElement(By.id("submit"));
	}
	
	@Test
	public void PerformTest() throws InterruptedException {
		firstName.sendKeys("Sagar");
		
		lastName.sendKeys("Ksy");
		
		email.sendKeys("sagar.ksy@gmail.com");
		
		for (WebElement genders : gender) {
		    String value = genders.getAttribute("value");

		    if (value.equals("Male")) {
		    	genders.click();
		        break;
		    }
		}
		
		mobile.sendKeys("1234567890");
		
		dob.click();
		WebElement month = driver.findElement(By.xpath("//select[@class=\"react-datepicker__month-select\"]"));
		Select months = new Select(month);
		months.selectByVisibleText("April");
		
		WebElement year = driver.findElement(By.xpath("//select[contains(@class, \"datepicker__year-select\")]"));
		Select years =  new Select(year);
		years.selectByVisibleText("1997");
		WebElement date = driver.findElement(By.xpath("//div[@role='gridcell' and @aria-label='Choose Saturday, April 26th, 1997']"));
		date.click();
		
		subject.sendKeys("Automating form");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		WebElement sports = driver.findElement(By.xpath("//label[text()='Sports']"));

		js.executeScript("arguments[0].scrollIntoView({block:'center'});",sports);


		sports.click();

		music.click();
		
		address.sendKeys("Sandur");
		
		state.sendKeys("Haryana");
		state.sendKeys(Keys.ENTER);
		
		city.sendKeys("Karnal");;
		city.sendKeys(Keys.ENTER);

		submit.click();
		
	}
}

