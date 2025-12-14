package Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import Page.Baseclass;
import Page.HomePage;


public class Filter extends Baseclass {

	@Test
	public void Filters() {

		// * This method will attempt to instantiate the class given to it, preferably
		// using a constructor
//		   * which takes a WebDriver instance as its only argument or falling back on a no-arg constructor.
//		   * An exception will be thrown if the class cannot be instantiated.

		HomePage homepage = PageFactory.initElements(driver, HomePage.class);
		homepage.filter("za");
		
	
		
		
		

	}

}