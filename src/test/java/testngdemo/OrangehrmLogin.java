package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import org.testng.annotations.Test;

public class OrangehrmLogin {
	
	WebDriver Driver;
	
	@BeforeClass
	
	public void setup() throws InterruptedException {
		
		Driver = new FirefoxDriver();
		
	}
		
		//Browser Launch
		
		@Test
		
		public void login() throws InterruptedException {
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Driver.manage().window().maximize();
		Thread.sleep(2000);
		
	    WebElement uname = Driver.findElement(By.name("username"));
	    uname.sendKeys("Admin");
	    
	    WebElement pword = Driver.findElement(By.name("password"));
	    pword.sendKeys("admin123");
	    
	    Driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
	    
	}
	
	@AfterClass
	    
	    public void teardown() throws InterruptedException {
	    	
	    	Thread.sleep(2000);
	    	Driver.close();
		
		
		
	}
		
	

}
