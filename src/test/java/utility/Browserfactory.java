package utility;

import java.time.Duration;
//import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class Browserfactory {
	public static WebDriver startApplication(WebDriver driver, String browserName, String appUrl) {
		if (browserName.equals("Chrome")) {
			
			driver = new ChromeDriver();
		} else if (browserName.equals("Edge")) {
			
			driver = new EdgeDriver();
		} else if (browserName.equals("Firefox")) {
			
			driver = new FirefoxDriver();
		} else {
			System.err.println("Wrong driver");
		}

		// pageLoadTimeout:- Sets the amount of time to wait for a page load to complete
		// before throwing
		// an error.
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

		driver.manage().window().maximize();
		driver.get(appUrl);

		// Specifies the amount of time the driver should wait when searching for an
		// element if it is
		// not immediately present.

//		Increasing the implicit wait timeout should be used judiciously as it will have an adverse
//	      effect on test run time, especially when used with slower location strategies like XPath.

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebElement uname = driver.findElement(By.id("user-name"));

		uname.sendKeys("standard_user");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		WebElement pswd = driver.findElement(By.id("password"));

		pswd.sendKeys("secret_sauce");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		driver.findElement(By.id("login-button")).click();

		return driver;

	}

	public static void quitBrowser(WebDriver driver) {
		driver.close();
	}

}