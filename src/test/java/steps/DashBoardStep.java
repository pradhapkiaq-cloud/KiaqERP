package steps;

import java.awt.AWTException;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DashBoardPage;

public class DashBoardStep extends BaseClass{
	
	DashBoardPage dp=new DashBoardPage(driver);
	
	String name;
	@Given("User Clicks The Dashboard Button")
	public void userClicksTheDashboardButton() throws AWTException, InterruptedException {
		
		Thread.sleep(3000);
		enter();
		dp.dashBoardBTN();
	}
	@Then("User Validates The Dashboard Welcome Message")
	public void userValidatesTheDashboardWelcomeMessage() {
		dp.welComeMSG();
		System.out.println(dp.welComeMSG());
	    
	}
	
	@Given("User Clicks The Select Date Range Button")
	public void userClicksTheSelectDateRangeButton() {
	    dp.dateRangeBTN();
	}
	@When("User Selects The From Date and To Date")
	public void userSelectsTheFromDateAndToDate() throws AWTException {
		dp.fromDateBTN();
		dp.toDate();
	   
	}
	@Then("User validates The Selected Date range is Diplayed")
	public void userValidatesTheSelectedDateRangeIsDiplayed() {
		Assert.assertTrue("Date",isDisplayed(dp.dateBtn));
	  getText(dp.dateBtn); 
	}

	@When("user verify the Quick analyze wit AI Banner is Displayed")
	public void userVerifyTheQuickAnalyzeWitAIBannerIsDisplayed() {
		Assert.assertTrue(isDisplayed(dp.bannerMsg));
		name=getText(dp.bannerMsg);
		System.out.println(name);   
	}
	@When("user click the start insight button")
	public void userClickTheStartInsightButton() {
		explicitWaitClickable(dp.startInsightBtn);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", dp.startInsightBtn);
		navigateBack();
		
	   
	}



}
