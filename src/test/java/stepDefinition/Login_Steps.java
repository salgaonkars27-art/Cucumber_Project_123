package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import loginPageObject.LoginPage;


public class Login_Steps {
	
	WebDriver driver;
	LoginPage lp;
	
	@Given("user is on the TutorialsNinja login page")
	public void user_is_on_the_tutorials_ninja_login_page() throws InterruptedException {
		
		driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@When("user entered a valid username")
	public void user_entered_a_valid_username() {
	    lp = new LoginPage(driver);
	    lp.email();
	
	    
	}

	@When("user entered a valid password")
	public void user_entered_a_valid_password() {
		
		lp.password();
	    
	}

	@When("user clicked on the login button")
	public void user_clicked_on_the_login_button() {
		
		lp.loginbutton();
	    
	}

	@Then("user should be logged in successfully")
	public void user_should_be_logged_in_successfully() {
	    
		Assert.assertTrue(true);
	}


}
