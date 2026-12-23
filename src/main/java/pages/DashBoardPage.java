package pages;

import java.awt.AWTException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.aventstack.extentreports.util.Assert;

import base.BaseClass;


public class DashBoardPage extends BaseClass{
	
	//private WebDriver driver;
	
	public DashBoardPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (xpath = "//a[@title='Dashboard']")
	public WebElement dashBoardBtn;
	
	@FindBy (xpath = "(//div[@class='min-w-0'])[1]")
	public WebElement welcomeMsg;
	
	@FindBy (xpath = "//button[normalize-space()='Select Date Range']")
	public WebElement dateRangeBtn;
	
	@FindBy (xpath = "//input[@name='datefrom']")
	public WebElement fromDateBtn;
	
	@FindBy ( xpath = "//input[@name='dateto']")
	public WebElement toDateBtn;
	
	@FindBy (xpath="//div[@class='relative font-semibold shrink-0']")
	public WebElement dateBtn;
	
	@FindBy (xpath="//h2[contains(text(),'Quick Analyze with AI')]")
	public WebElement bannerMsg;
	
	@FindBy (xpath = "//button[normalize-space()='Start Insight']")
	public WebElement startInsightBtn; 
	
	public void dashBoardBTN() {
		dashBoardBtn.click();
	}
	
	public String welComeMSG() {
		return welcomeMsg.getText();
		
	}
	
	public void dateRangeBTN() {
		dateRangeBtn.click();
	}
	
	public void fromDateBTN() throws AWTException {
		fromDateBtn.click();
		esc();
		fromDateBtn.sendKeys("2024-12-10");
	
	}
	public void toDate() throws AWTException {
		toDateBtn.click();
		enter();
	}
	
}
