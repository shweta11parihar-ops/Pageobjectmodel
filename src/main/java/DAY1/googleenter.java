package DAY1;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class googleenter {

	public static void main(String[] args) throws InterruptedException {

		// setup

		WebDriver driver = new ChromeDriver();

		// browser launch

				driver.get("https://www.google.com/");
				// browser maximize

				driver.manage().window().maximize();

				Thread.sleep(2000);

				Actions act = new Actions(driver);

				WebElement ele = driver.findElement(By.id("APjFqb"));

				ele.sendKeys("Seleneium");

				Thread.sleep(1000);

				act.sendKeys(Keys.ENTER).perform();

				Thread.sleep(4000);

				driver.close();
				
	}}
