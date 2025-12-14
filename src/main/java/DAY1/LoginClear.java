package DAY1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginClear {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();

		// Browser launch

		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
		driver.manage().window().maximize();
		
		

		WebElement uname = driver.findElement(By.id("Email"));
		
		uname.clear();

		uname.sendKeys("admin@yourstore.com");
		Thread.sleep(2000);

		WebElement pswd = driver.findElement(By.id("Password"));
		
		pswd.clear();

		pswd.sendKeys("admin");
		Thread.sleep(2000);

		//driver.findElement(By.id("buttons")).click();
		driver.findElement(By.xpath("//*[@id=\"main\"]/div/div/div/div[2]/div[1]/div/form/div[3]/button")).click();


		Thread.sleep(2000);
		driver.close();

	}

		

	}


