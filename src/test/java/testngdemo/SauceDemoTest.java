package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SauceDemoTest {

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
	public void Add_to_cart() throws InterruptedException {

		driver.findElement(By.name("add-to-cart-sauce-labs-backpack")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a")).click();
	}

	@Test
	public void Filter() throws InterruptedException {

		WebElement ele = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));

		Select drp = new Select(ele);

		drp.selectByValue("lohi");

	}

}