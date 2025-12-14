package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Saucedemo1 {

	WebDriver driver;

	@BeforeMethod
	public void setup() throws InterruptedException {
		driver = new FirefoxDriver();

		// browser launch

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		Thread.sleep(2000);

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();

	}

	@AfterMethod
	public void teardown() throws InterruptedException {
		Thread.sleep(2000);
		driver.close();
	}

	@Test
	public void remove_from_cart() throws InterruptedException {

		driver.findElement(By.name("add-to-cart-sauce-labs-backpack")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();

		Thread.sleep(2000);

		driver.findElement(By.id("remove-sauce-labs-backpack")).click();

	}

	@Test
	public void checkout_from_cart() throws InterruptedException {

		driver.findElement(By.name("add-to-cart-sauce-labs-backpack")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();

		Thread.sleep(2000);

		driver.findElement(By.id("checkout")).click();

		WebElement fnmae = driver.findElement(By.name("firstName"));

		fnmae.sendKeys("Rahul");

		Thread.sleep(1000);

		WebElement lname = driver.findElement(By.name("lastName"));

		lname.sendKeys("Yadav");

		Thread.sleep(1000);

		WebElement pcode = driver.findElement(By.name("postalCode"));

		pcode.sendKeys("220291");

		Thread.sleep(1000);

		driver.findElement(By.id("continue")).click();

	}

}