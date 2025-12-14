package testngdemo;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Orangehrm2 {

	WebDriver driver;
	@BeforeMethod
	public void setup() throws InterruptedException 
	
	{
				
		driver = new FirefoxDriver();
		Thread.sleep(2000);
		
		//browser launch
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//Login
		
		    WebElement uname = driver.findElement(By.name("username"));
		    uname.sendKeys("Admin");
		    
		    WebElement pword = driver.findElement(By.name("password"));
		    pword.sendKeys("admin123");
		    
		    driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
		    Thread.sleep(2000);
	}
	@AfterMethod
	public void teardown() throws InterruptedException 
	
	{
		Thread.sleep(2000);
		driver.close();
		
	}
	
	
	@Test
	
	public void Reset() throws Exception {
		
		ScreenRecorderUtil.startRecord("Reset");
		
		driver.findElement(By.xpath("/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")).click();
		Thread.sleep(2000);
		WebElement sysuser = driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input"));
		sysuser.sendKeys("Admin");
		  
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("/html/body/div/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[1]")).click();
		Thread.sleep(2000);
		
		TakesScreenshot sc2 = ((TakesScreenshot) driver);
		File src2 = sc2.getScreenshotAs(OutputType.FILE);
		File f22 = new File("C:\\fileupload\\reset.png");
		FileUtils.copyFile(src2, f22);
		
		ScreenRecorderUtil.stopRecord();
		
	}
	
}
		

