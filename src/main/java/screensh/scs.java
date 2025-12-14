package screensh;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class scs {

	public static void main(String[] args) throws InterruptedException, IOException {

		WebDriver driver = new FirefoxDriver();

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		Thread.sleep(2000);

		driver.findElement(By.id("login-button")).click();
	
		
		TakesScreenshot sc = ((TakesScreenshot) driver);
		File src = sc.getScreenshotAs(OutputType.FILE);
		File f2 = new File("C:\\fileupload\\Login.png");
		FileUtils.copyFile(src, f2);
		
		//driver.switchTo().alert().accept();
		Thread.sleep(5000);
		
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		Thread.sleep(2000);
		
		TakesScreenshot f1 = ((TakesScreenshot) driver);
		File src1 = f1.getScreenshotAs(OutputType.FILE);
		File f3 = new File("C:\\fileupload\\Addcart.png");
		FileUtils.copyFile(src1, f3);
		
		
		driver.findElement(By.id("shopping_cart_container")).click();
		Thread.sleep(2000);
				
		
		driver.findElement(By.xpath("//*[@id=\"checkout\"]")).click();
		Thread.sleep(2000);
		
		TakesScreenshot f4 = ((TakesScreenshot) driver);
		File src2 = f4.getScreenshotAs(OutputType.FILE);
		File f5 = new File("C:\\fileupload\\checkout.png");
		FileUtils.copyFile(src2, f5);
		
		
		
}}