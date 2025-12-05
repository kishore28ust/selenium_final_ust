package stepdefinition;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.devtools.v140.page.model.Screenshot;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobject.login;

public class tc2_invalidlogin {
	WebDriver driver = login.driver;

     @Given("user in login page")
     public void user_in_login_page() {
    // Write code here that turns the phrase above into concrete actions
    	 System.out.println("The User is on the login page");
}
	
	
	@When("the user enters invalid Username {string} and Password {string}")
	public void the_user_enters_invalid_Username_and_Password(String Username, String Password) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		login.launch();
	    login.username(Username);
	    login.password(Password);
	    login.loginClick();
	    System.out.println("Enters valid credentials");
	    driver.quit();
		System.out.println("invalid credentials");
	}
	
	@Then("system displays invalid credentials")
	public void system_displays_invalid_credentials() {
	    // Write code here that turns the phrase above into concrete actions
		String expurl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		String acturl = driver.getCurrentUrl();
		if(acturl.contains(expurl)) {
			assertTrue(true);
		}
		
		else {
			assertTrue(false);
		}
		
		System.out.println("System displays invalid credentials");
				
	}
	    
}
