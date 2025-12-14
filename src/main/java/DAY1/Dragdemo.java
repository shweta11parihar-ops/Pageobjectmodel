package DAY1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Dragdemo {

	public static void main(String[] args) throws InterruptedException {
		
		// setup

				WebDriver driver = new ChromeDriver();

				// browser launch

				driver.get("https://the-internet.herokuapp.com/drag_and_drop");

				// browser maximize

				driver.manage().window().maximize();

				Thread.sleep(2000);

				WebElement from = driver.findElement(By.id("column-a"));

				WebElement to = driver.findElement(By.id("column-b"));

				Actions builder = new Actions(driver);

				builder.dragAndDrop(from, to).perform();

				Thread.sleep(3000);
				// browser close

				driver.close();

			}

		
}
