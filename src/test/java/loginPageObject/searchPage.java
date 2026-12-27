package loginPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class searchPage {

	WebDriver driver;
	
	public searchPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By st=By.xpath("//input[@name='search']");
	By cs=By.xpath("//span//button[@type='button']");
	
	public void searchText() {
		driver.findElement(st).sendKeys("iMac");
	}
	
	public void clickSearch() 
	{
		driver.findElement(cs).click();
		
	}
	
	
	
}