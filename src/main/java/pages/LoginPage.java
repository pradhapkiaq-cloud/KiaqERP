package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class LoginPage extends BaseClass{
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy (xpath = "(//input[@name='email'])[2]")
	public WebElement userName;
	
	@FindBy (xpath ="(//input[@name='password'])[2]")
	public WebElement passWord;
	
	@FindBy (xpath ="//button[text()='Login']")
	public WebElement loginBtn;
	
	public void enterUserName(String User) {
		
		userName.click();
		userName.sendKeys(User);
	}
	
	public void enterPassword(String pass) {
		passWord.click();
		passWord.sendKeys(pass);
	}
	
	public void loginBtnClk() {
		loginBtn.click();
	}

}

