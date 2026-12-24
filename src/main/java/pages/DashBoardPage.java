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
	
	@FindBy (xpath = "(//button[normalize-space(text()='Done')])[10]")
	public WebElement doneBtn;
	
	@FindBy (xpath="//h2[contains(text(),'Quick Analyze with AI')]")
	public WebElement bannerMsg;
	
	@FindBy (xpath = "//button[normalize-space()='Start Insight']")
	public WebElement startInsightBtn; 
	
	@FindBy (xpath = "(//div[@class='flex items-center'])[1]")
	public WebElement revenuetxt;
	
	@FindBy (xpath = "(//div[@class='recharts-wrapper'])[1]")
	public WebElement revenueChart;
	
	@FindBy(xpath= "(//div[@class='flex items-center'])[2]")
	public WebElement recivables;
	
	@FindBy(xpath="(//div[@class='recharts-wrapper'])[2]")
	public WebElement recivablesChart;
	
	@FindBy (xpath = "(//div[@class='flex items-center'])[3]")
	public WebElement paymentRecived;
	
	@FindBy (xpath ="(//div[@class='recharts-wrapper'])[3]")
	public WebElement paymentRecivedChart;
	
	@FindBy (xpath = "(//div[@class='flex items-center'])[4]")
	public WebElement netProfit;
	
	@FindBy (xpath = "(//div[@class='recharts-wrapper'])[4]")
	public WebElement netProfitChart;
	
	@FindBy (xpath = "//select[@class='rounded-lg border-2 border-slate-500 bg-white p-1.5 py-1 text-xs text-slate-500 outline-none lg:p-2 lg:py-1.5 lg:text-sm']")
	public WebElement timeFrameBtn;
	
	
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
