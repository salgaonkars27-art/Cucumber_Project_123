package loginPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		
		this.driver = driver;
	}
	
	//Locators 
		By eid=By.xpath("//input[@name='email']");
		
		By pwd=By.xpath("//input[@name='password']");
		
		By lb=By.xpath("//input[@type='submit']");
		
	
		
		
		//Action methods
		public void email()
		{
			driver.findElement(eid).sendKeys(" Test_123456789@gmail.com");

		}
		
		public void password()
		{
			driver.findElement(pwd).sendKeys("Test_123456789@gmail.com");

		}
		
		public void loginbutton()
		{
			driver.findElement(lb).click();

		}
		
		


}
