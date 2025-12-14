package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class methodpriority {
	  
	
	WebDriver driver;
	
	@BeforeMethod
	public void setup() throws InterruptedException{
		
		driver=new FirefoxDriver();
		
		Thread.sleep(4000);
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		Thread.sleep(4000);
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
		Thread.sleep(4000);
		driver.close();
	}
	
	@Test(priority = 2)
	public void add_to_cart() throws InterruptedException {
		
		 driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
		 
		 Thread.sleep(3000);
		 
		 driver.findElement(By.id("shopping_cart_container")).click();
		 Thread.sleep(3000);
	}
	
	@Test(priority = 1)
	public void filter() {
		WebElement ele = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));

		Select drp = new Select(ele);

		drp.selectByValue("lohi");
	}
	
	


}


