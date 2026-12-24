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
		click(dp.doneBtn);
	   
	}
	@Then("User validates The Selected Date range is Diplayed")
	public void userValidatesTheSelectedDateRangeIsDiplayed() {
		Assert.assertTrue("Date",isDisplayed(dp.dateBtn));
	  getText(dp.dateBtn); 
	}

	@When("user verify the Quick analyze wit AI Banner is Displayed")
	public void userVerifyTheQuickAnalyzeWitAIBannerIsDisplayed() {
		Assert.assertTrue(isDisplayed(dp.bannerMsg));
		getText(dp.bannerMsg);
		  
	}
	@When("user click the start insight button")
	public void userClickTheStartInsightButton() {
		explicitWaitClickable(dp.startInsightBtn);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", dp.startInsightBtn);
		navigateBack();
		implicitWait(20);
		System.out.println(getText(dp.revenuetxt));
		
	}
	
	@Given("user verify the total revenue on dashboard summary cards")
	public void userVerifyTheTotalRevenueOnDashboardSummaryCards() {
		implicitWait(20);
		Assert.assertTrue(isDisplayed(dp.revenuetxt));
		Assert.assertTrue(isDisplayed(dp.revenueChart));
		System.out.println(getText(dp.revenuetxt));
		
		
	}
	@When("user verify the recivables on dashboard summary cards")
	public void userVerifyTheRecivablesOnDashboardSummaryCards() {
		Assert.assertTrue(isDisplayed(dp.recivables));
		Assert.assertTrue(isDisplayed(dp.recivablesChart));
		getText(dp.recivables);
	   
	}
	@When("user verify the payment recived on dashboard summary cards")
	public void userVerifyThePaymentRecivedOnDashboardSummaryCards() {
		Assert.assertTrue(isDisplayed(dp.paymentRecived));
		Assert.assertTrue(isDisplayed(dp.paymentRecivedChart));
		getText(dp.paymentRecived);
	}
	@Then("user verify the net profit on dashboard summary cards")
	public void userVerifyTheNetProfitOnDashboardSummaryCards() {
		Assert.assertTrue(isDisplayed(dp.netProfit));
		Assert.assertTrue(isDisplayed(dp.netProfitChart));
		System.out.println(getText(dp.netProfit));

	}
	@Given("user clicks the timeframe dropdown on the dashboard page")
	public void userClicksTheTimeframeDropdownOnTheDashboardPage() {
		explicitWaitClickable(dp.timeFrameBtn);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(0,1000);", dp.timeFrameBtn);
		click(dp.timeFrameBtn);
	    
	}
	@When("user selects timeframe value from the TimeFrame")
	public void userSelectsTimeframeValueFromTheTimeFrame() throws AWTException {
	   selectByIndex(dp.timeFrameBtn, 0);
	   esc();
	   selectByIndex(dp.timeFrameBtn, 1);
	   esc();
	   selectByIndex(dp.timeFrameBtn, 2);
	}
	@When("user checks the selected value is displayed or not")
	public void userChecksTheSelectedValueIsDisplayedOrNot() throws AWTException {
		   esc();
		   Assert.assertTrue(isDisplayed(dp.timeFrameBtn));
	}




}
