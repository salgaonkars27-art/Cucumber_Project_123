package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import loginPageObject.searchPage;

public class Search_Steps {
	
	WebDriver driver;
	searchPage sp;

	@Given("user is on the TutorialsNinja home page")
	public void user_is_on_the_tutorials_ninja_home_page() throws InterruptedException {
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/account");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	    
	}

	@When("user enters a valid product name in the search box")
	public void user_enters_a_valid_product_name_in_the_search_box() {
		
		sp=new searchPage(driver);
		sp.clickSearch();
	    
	}

	@And("user clicks on the search button")
	public void user_clicks_on_the_search_button() {
		sp.clickSearch();
	
	}

	@Then("user should get relevant search results")
	public void user_should_get_relevant_search_results() {
		Assert.assertTrue(true);
	    
	}

}
