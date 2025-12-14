package Test;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import Page.Baseclass;
import Page.HomePage;

public class Filter1 extends Baseclass {
	@ Test
	public void Hightolow() {
	
	HomePage homepage = PageFactory.initElements(driver, HomePage.class);
	homepage.filter("hilo");

}
}