package stepdefinition;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobject.login;

public class tc1_validlogin {

	WebDriver driver = login.driver;
	
	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("The User is on the login page");
	}
	@When("the user enters Username {string} and Password {string}")
	public void the_user_enters_Username_and_Password(String Username, String Password) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		Thread.sleep(10000);
		login.launch();
	    login.username(Username);
	    login.password(Password);
	    login.loginClick();
	    System.out.println("Enters valid credentials");
	    driver.quit();
		System.out.println("Enters valid credentials");
	}
	@Then("users logged in")
	public void users_logged_in() {
	    // Write code here that turns the phrase above into concrete actions
			String expurl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
			String acturl = driver.getCurrentUrl();
			if(acturl.contains(expurl)) {
				assertTrue(true);
			}
			else {
				assertTrue(false);
			}
			System.out.println("User enters into the login page");
					
		}
	}
	

