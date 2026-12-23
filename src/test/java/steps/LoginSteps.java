package steps;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps extends BaseClass{
	
	LoginPage lp=new LoginPage(driver);
	
	@Given("User Successfully Launch The Application")
	public void userSuccessfullyLaunchTheApplication() {
		
	    System.out.println("Application Started");
	}
	@When("User Enters The Valid UserName {string}")
	public void userEntersTheValidUserName(String UserName) {
	    lp.enterUserName(UserName);
	}
	@When("User Enters The valid Password {string}")
	public void userEntersTheValidPassword(String Password) {
		
		lp.enterPassword(Password);
	    
	}
	
	@When("user Click The Login Button")
	public void userClickTheLoginButton() {
	    lp.loginBtnClk();
	}
	@Then("User Successfully Logged in The Application")
	public void userSuccessfullyLoggedInTheApplication() {
	    
	}



}
