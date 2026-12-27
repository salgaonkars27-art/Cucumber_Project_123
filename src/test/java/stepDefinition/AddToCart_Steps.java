package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import loginPageObject.LoginPage;

public class AddToCart_Steps {
	
	WebDriver driver;
	LoginPage lp;
	
	@Given("user is on the TutorialsNinja login page")
	public void user_is_on_the_tutorials_ninja_login_page() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@When("user selects the required product")
	public void user_selects_the_required_product() {
	    
	}

	@When("user clicks on the Add to Cart button")
	public void user_clicks_on_the_add_to_cart_button() {
	    
	}

	@Then("the product should be successfully added to the shopping cart")
	public void the_product_should_be_successfully_added_to_the_shopping_cart() {
	    
	}

	@Then("user should see a success message confirming the product is added to the cart")
	public void user_should_see_a_success_message_confirming_the_product_is_added_to_the_cart() {
	    
	}

	@When("user navigates to the shopping cart")
	public void user_navigates_to_the_shopping_cart() {
	    
	}

	@Then("the selected product should be displayed in the shopping cart")
	public void the_selected_product_should_be_displayed_in_the_shopping_cart() {
	    
	}




}
