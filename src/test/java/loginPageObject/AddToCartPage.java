package loginPageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCartPage {
	
WebDriver driver;
	
	public AddToCartPage(WebDriver driver)
	{
		
		this.driver = driver;
	}
	
	By searchBox=By.xpath("//input[@name='search']");
	By csb=By.xpath("//span//button[@type='button']");
	By slctprdct=By.xpath("//img[@title='MacBook']");
	By catc=By.xpath("//button[@id='button-cart']");
	By shoppingCart=By.xpath("//header//div//button[@data-toggle='dropdown']");
	
	
	
	public void searchProduct() {
		
		driver.findElement(searchBox).sendKeys("mac book");
	}
	
	public void clickSearchButton() {
		
		driver.findElement(csb).click();
		
	}
	
	public void selectProduct() {
		
		driver.findElement(slctprdct).click();
		
	}
	
	public void clickAddToCart() {
		
		driver.findElement(catc).click();
		}
	
	public void clickShoppingCart() {
		
		driver.findElement(shoppingCart).click();
		
	}
	
	

}
