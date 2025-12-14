package testngdemo;

import java.io.File;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SecClass {
	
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
	public void Filter2() throws Exception {
		
		ScreenRecorderUtil.startRecord("Filter2");
		Thread.sleep(2000);

		WebElement ele = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));

		Select drp = new Select(ele);

		drp.selectByValue("za");
		
		TakesScreenshot sc2 = ((TakesScreenshot) driver);
		File src2 = sc2.getScreenshotAs(OutputType.FILE);
		File f22 = new File("C:\\fileupload\\ZtoA.png");
		FileUtils.copyFile(src2, f22);
		
	   ScreenRecorderUtil.stopRecord();

	}


}
