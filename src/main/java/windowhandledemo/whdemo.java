package windowhandledemo;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class whdemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.manage().window().maximize();

		Thread.sleep(3000);

		driver.findElement(By.linkText("OrangeHRM, Inc")).click();

		Set<String> wids = driver.getWindowHandles();

		List<String> windowlist = new ArrayList<String>(wids);
		
		String pwid = windowlist.get(0);

		String cwid = windowlist.get(1);

		driver.switchTo().window(cwid);

		Thread.sleep(5000);

		driver.switchTo().window(pwid);

		Thread.sleep(3000);
		driver.quit();

	}

}

