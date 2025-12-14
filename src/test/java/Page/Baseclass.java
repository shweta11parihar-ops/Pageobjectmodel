package Page;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import utility.Browserfactory;

public class Baseclass {

	public WebDriver driver;

	@BeforeClass
	public void setup() {
		driver = Browserfactory.startApplication(driver, "Chrome", "https://www.saucedemo.com/");

	}

	@AfterClass
	public void teardown() {
		Browserfactory.quitBrowser(driver);
	}

}