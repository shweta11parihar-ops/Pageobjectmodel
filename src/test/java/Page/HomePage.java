package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver ldriver) {

		this.driver = ldriver;

	}

	@FindBy(id = "add-to-cart-sauce-labs-backpack")
	WebElement Sauce_Labs_Backpack;

	@FindBy(id = "shopping_cart_container")
	WebElement cart_icon;

	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement filter;

	public void add_to_cart() {
		Sauce_Labs_Backpack.click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		cart_icon.click();
	}

	public void filter(String value_to_filter) {

		Select drp = new Select(filter);

		drp.selectByValue(value_to_filter);

	}

}