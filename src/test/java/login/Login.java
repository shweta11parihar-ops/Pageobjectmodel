package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Login {

	WebDriver driver;

    @BeforeClass
    public void setup() {
              driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void loginTest() {
      
        driver.get("https://www.saucedemo.com/");

       
        WebElement usernameInput = driver.findElement(By.id("user-name"));
        WebElement passwordInput = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

      
        usernameInput.sendKeys("standard_user");
        passwordInput.sendKeys("secret_sauce");
        loginButton.click();

    
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Assert that login was successful by checking URL or a specific element
        //String currentUrl = driver.getCurrentUrl();
        //Assert.assertTrue(currentUrl.contains("inventory.html"), "Login failed: Did not reach inventory page.");


    }

    @AfterClass
    public void teardown() {
     
            driver.quit();
        
    }

}
