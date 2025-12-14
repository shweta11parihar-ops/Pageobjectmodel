package Handleallelements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class allelements {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://artoftesting.com/samplesiteforselenium");
		
		driver.manage().window().maximize();
		driver.findElement(By.linkText("This is a link")).click();
		Thread.sleep(2000);
		
		WebElement tbox = driver.findElement(By.id("fname"));
		tbox.sendKeys("ABC");
		Thread.sleep(2000);
		
		driver.findElement(By.id("idOfButton")).click();
		Thread.sleep(2000);		
		
		driver.findElement(By.id("female")).click();
		Thread.sleep(1000);
		
		List<WebElement> ele =driver.findElements(By.xpath("//input[@type='checkbox']"));
		for(WebElement chekb : ele) {
			
			Thread.sleep(1000);
			chekb.click();
		}
		
		driver.findElement(By.xpath("//*[@id=\"AlertBox\"]/button")).click();
		driver.switchTo().alert().accept();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//*[@id=\"ConfirmBox\"]/button")).click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept();
		//Thread.sleep(2000);
		
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
		
		WebElement from = driver.findElement(By.xpath("//*[@id=\"myImage\"]"));
		WebElement to = driver.findElement(By.id("targetDiv"));
		Actions builder = new Actions (driver);
		builder.dragAndDrop(from,to).perform();
		Thread.sleep(2000);		
		
		
		driver.close();

}}