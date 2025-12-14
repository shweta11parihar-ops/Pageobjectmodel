package Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import Page.Baseclass;
import Page.HomePage;


public class addtocart extends Baseclass {

	@Test
	public void addtocarts() {

		// * This method will attempt to instantiate the class given to it, preferably
		// using a constructor
//		   * which takes a WebDriver instance as its only argument or falling back on a no-arg constructor.
//		   * An exception will be thrown if the class cannot be instantiated.

		HomePage homepage = PageFactory.initElements(driver, HomePage.class);
		//HomePage homepage = new HomePage(driver);

		homepage.add_to_cart();

	}

} 