package DAY1;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class enterkey {

	public static void main(String[] args) throws InterruptedException {

		// setup

		WebDriver driver = new ChromeDriver();

		// browser launch

		driver.get("https://the-internet.herokuapp.com/key_presses");
		// browser maximize

		driver.manage().window().maximize();

		Thread.sleep(2000);

		Actions act = new Actions(driver);

		act.sendKeys(Keys.ENTER).perform();

		Thread.sleep(2000);

		act.sendKeys(Keys.ALT).perform();

		Thread.sleep(2000);

		driver.close();

	}

}