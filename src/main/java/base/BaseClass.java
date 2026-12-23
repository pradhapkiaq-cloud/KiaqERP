package base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.NoSuchElementException;
import java.util.logging.FileHandler;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.collect.Table.Cell;
import com.mongodb.MapReduceCommand.OutputType;

public class BaseClass {
	
	
	public static WebDriver driver;//instance variable
	//=================BROWSER==================
	public static WebDriver browserLaunch() {
		 driver = new ChromeDriver();//local variable
		return driver;			
		
		}
	public static void maximize() {
		driver.manage().window().maximize();
	}
	
	public static void openUrl(String url) {
		driver.get(url);
		
		
	}
	 public static void close() {
	        driver.close();
	    }

	    public static void quit() {
	        driver.quit();
	    }
	  
	    //===============INSERT DATA TO EXCEL========================
	    public static void writeExcelData(String filePath,
	            String sheetName,
	            int rowNum,
	            int cellNum,
	            String value) throws IOException {

	FileInputStream fis = new FileInputStream(filePath);

	XSSFWorkbook workbook = new XSSFWorkbook(fis);

	XSSFSheet sheet = workbook.getSheet(sheetName);

	if (sheet.getRow(rowNum) == null) {
	sheet.createRow(rowNum);
	}

	if (sheet.getRow(rowNum).getCell(cellNum) == null) {
	sheet.getRow(rowNum).createCell(cellNum);
	}

	sheet.getRow(rowNum).getCell(cellNum).setCellValue(value);

	fis.close();

	FileOutputStream fos = new FileOutputStream(filePath);

	workbook.write(fos);

	fos.close();
	workbook.close();

	System.out.println("Data written successfully.");
	}

	   

	    // ================= Navigation =================

	    public static void navigateTo(String url) {
	        driver.navigate().to(url);
	    }

	    public static void navigateBack() {
	        driver.navigate().back();
	    }

	    public static void navigateForward() {
	        driver.navigate().forward();
	    }

	    public static void refresh() {
	        driver.navigate().refresh();
	    }

	    // ================= Waits =================

	    public static void implicitWait(int seconds) {
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	    }

	    public static WebElement explicitWaitClickable(WebElement element) {
	        return new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
	    }

	    public static WebElement explicitWaitVisible(By locator) {
	        return new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    // ================= Alerts =================

	    public static void acceptAlert() {
	        driver.switchTo().alert().accept();
	    }

	    public static void dismissAlert() {
	        driver.switchTo().alert().dismiss();
	    }

	    public static void sendKeysToAlert(String text) {
	        driver.switchTo().alert().sendKeys(text);
	    }

	    // ================= WebElement Actions =================

	    public static void click(WebElement element) {
	        element.click();
	    }

	    public static void sendKeys(WebElement element, String value) {
	        element.clear();
	        element.sendKeys(value);
	    }

	    public static void clearField(WebElement element) {
	        element.clear();
	    }

	    public static String getText(WebElement element) {
	        return element.getText();
	    }

	    public static String getAttribute(WebElement element, String attr) {
	        return element.getAttribute(attr);
	    }

	    // ================= Actions Class =================

	    public static void rightClick(WebElement element) {
	        new Actions(driver).contextClick(element).perform();
	    }

	    public static void doubleClick(WebElement element) {
	        new Actions(driver).doubleClick(element).perform();
	    }

	    public static void moveToElement(WebElement element) {
	        new Actions(driver).moveToElement(element).perform();
	    }

	    public static void dragAndDrop(WebElement source, WebElement target) {
	        new Actions(driver).dragAndDrop(source, target).perform();
	    }

	    // ================= Dropdown =================

	    public static void selectByIndex(WebElement element, int index) {
	        new Select(element).selectByIndex(index);
	    }

	    public static void selectByValue(WebElement element, String value) {
	        new Select(element).selectByValue(value);
	    }

	    public static void selectByVisibleText(WebElement element, String text) {
	        new Select(element).selectByVisibleText(text);
	    }

	    // ================= Frame =================

	    public static void switchToFrame(WebElement frame) {
	        driver.switchTo().frame(frame);
	    }

	    public static void switchToDefault() {
	        driver.switchTo().defaultContent();
	    }

	    // ================= JavaScript =================

	    public static void scrollToElement(WebElement element) {
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].scrollIntoView(true);", element);
	    }

	    public static void scrollDown() {
	        ((JavascriptExecutor) driver)
	                .executeScript("window.scrollBy(0,500)");
	    }

	    // ================= Robot =================

	    public static void pressEnter() throws AWTException {
	        Robot r = new Robot();
	        r.keyPress(KeyEvent.VK_ENTER);
	        r.keyRelease(KeyEvent.VK_ENTER);
	    }

	    // ================= Checkbox =================

	    public static void clickCheckBox(WebElement element) {
	        if (!element.isSelected()) {
	            element.click();
	        }
	    }

	    // ================= Safe Click =================

	    public static void safeClick(WebElement element) {
	        try {
	            explicitWaitClickable(element).click();
	        } catch (Exception e) {
	            ((JavascriptExecutor) driver)
	                    .executeScript("arguments[0].click();", element);
	        }
	    }

	    // ================= OTP =================

	    public static void enterOtp(String otp) {

	        List<WebElement> boxes = new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	                        By.cssSelector("input[type='text']")
	                ));

	        for (int i = 0; i < otp.length(); i++) {
	            boxes.get(i).sendKeys(String.valueOf(otp.charAt(i)));
	        }
	    }
	   
	    public static void esc() throws AWTException {
			  Robot r=new Robot();
			  r.keyPress(KeyEvent.VK_ESCAPE);
			  r.keyRelease(KeyEvent.VK_ESCAPE);
		  }
	    public static void enter() throws AWTException {
			 Robot r=new Robot();
			 r.keyPress(KeyEvent.VK_ENTER);
			 r.keyRelease(KeyEvent.VK_ENTER);
			 
		 }
	    //IsDisplayed
	    public boolean isDisplayed(WebElement element) {
	    	try {
	    		return element.isDisplayed();
	    	}catch(NoSuchElementException e) {
	    		return false;
	    	}
	    }
}
