package testng;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.comcast.crm.genericutility.Excel_Utility;
import com.comcast.crm.genericutility.FileUtility;
import com.comcast.crm.genericutility.JavaUtility;
import com.comcast.crm.genericutility.WebDriverUtility;
import com.comcast.crm.objectRepository.CreateCampaignPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;

public class CreateCampaignWithDifferentMethod {
	
	@Test(priority =0,invocationCount=2,enabled=true)
	public void CreateCampaignwithMandatoryDetails() throws Throwable
	{
	
	// Creating objects of Utilities
			FileUtility flib = new FileUtility();
			Excel_Utility elib = new Excel_Utility();
			JavaUtility jlib = new JavaUtility();
			WebDriverUtility wlib = new WebDriverUtility();
			
			// Reading the data from properties Files
			String BROWSER = flib.toReadDatFromPropFiles("browser");
			String URL = flib.toReadDatFromPropFiles("url");
			String UN = flib.toReadDatFromPropFiles("un");
			String PW = flib.toReadDatFromPropFiles("pw");
			
			// Reading Data from Excel Sheet
			String campName = elib.toReadDataFromExcel("CAMPAIGN", 1, 0);
			String tarSize = elib.toReadDataFromExcel("CAMPAIGN", 1, 1);
			
			// Get the Date
			//String reqDate = jlib.toGetRequiredDate(30);
			
			WebDriver driver = null;
			if (BROWSER.equals("chrome")) {
				ChromeOptions options = new ChromeOptions();
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				options.setExperimentalOption("prefs", prefs);
				driver = new ChromeDriver(options);
				} else if (BROWSER.equals("edge")) {
				// WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				} else {
				driver = new FirefoxDriver();
				}
			
				// Maximizing and entering the URL
			    driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      			driver.get(URL);
				driver.findElement(By.id("username")).sendKeys(UN);
				driver.findElement(By.id("inputPassword")).sendKeys(PW);
				driver.findElement(By.xpath("//button[text()='Sign In']")).click();

				driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
				driver.findElement(By.name("campaignName")).sendKeys(campName);
				WebElement size = driver.findElement(By.name("targetSize"));
				size.clear();
				size.sendKeys(tarSize);
				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOf(toastmsg));
				
				String msg = toastmsg.getText();
				if (msg.contains(campName)) {
					System.out.println("Campaign Verified and created");
				} else {
					System.out.println("Campaign not verified");
				}
				Thread.sleep(1000);

				driver.findElement(By.xpath("//button[@aria-label='close']")).click();
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
				
				Actions act = new Actions(driver);
				act.moveToElement(icon).perform();
				WebElement logout = driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
				logout.click();
				Thread.sleep(1000);
				driver.quit();
	}
	@Test(priority=1 ,dependsOnMethods="CreateCampaignwithMandatoryDetails")
	public void CreateCampaignwithStatusName() throws Throwable
	{
	
	// Creating objects of Utilities
			FileUtility flib = new FileUtility();
			Excel_Utility elib = new Excel_Utility();
			JavaUtility jlib = new JavaUtility();
			WebDriverUtility wlib = new WebDriverUtility();
			
			// Reading the data from properties Files
			String BROWSER = flib.toReadDatFromPropFiles("browser");
			String URL = flib.toReadDatFromPropFiles("url");
			String UN = flib.toReadDatFromPropFiles("un");
			String PW = flib.toReadDatFromPropFiles("pw");
			
			// Reading Data from Excel Sheet
			String campName = elib.toReadDataFromExcel("Campaign", 1, 0);
			String tarSize = elib.toReadDataFromExcel("Campaign", 1, 1);
			String status = elib.toReadDataFromExcel("Campaign", 1, 2);
			
			// Get the Date
			//String reqDate = jlib.toGetRequiredDate(30);
			
			WebDriver driver = null;
			if (BROWSER.equals("chrome")) {
				ChromeOptions options = new ChromeOptions();
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				options.setExperimentalOption("prefs", prefs);
				driver = new ChromeDriver(options);
				} else if (BROWSER.equals("edge")) {
				// WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				} else {
				driver = new FirefoxDriver();
				}
			
				// Maximizing and entering the URL
			    driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      			driver.get(URL);
				driver.findElement(By.id("username")).sendKeys(UN);
				driver.findElement(By.id("inputPassword")).sendKeys(PW);
				driver.findElement(By.xpath("//button[text()='Sign In']")).click();

				driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
				driver.findElement(By.name("campaignName")).sendKeys(campName);
				driver.findElement(By.name("campaignStatus")).sendKeys(status);
				WebElement size = driver.findElement(By.name("targetSize"));
				size.clear();
				size.sendKeys(tarSize);
				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOf(toastmsg));
				
				String msg = toastmsg.getText();
				if (msg.contains(campName)) {
					System.out.println("Campaign Verified and created");
				} else {
					System.out.println("Campaign not verified");
				}
				Thread.sleep(1000);

				driver.findElement(By.xpath("//button[@aria-label='close']")).click();
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
				
				Actions act = new Actions(driver);
				act.moveToElement(icon).perform();
				WebElement logout = driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
				logout.click();
				Thread.sleep(1000);
				driver.quit();
	}
	@Test(priority=2)
	public void CreateCampaignwithExpectedClosingDate() throws Throwable
	{
	
	// Creating objects of Utilities
			FileUtility flib = new FileUtility();
			Excel_Utility elib = new Excel_Utility();
			JavaUtility jlib = new JavaUtility();
			WebDriverUtility wlib = new WebDriverUtility();
			
			// Reading the data from properties Files
			String BROWSER = flib.toReadDatFromPropFiles("browser");
			String URL = flib.toReadDatFromPropFiles("url");
			String UN = flib.toReadDatFromPropFiles("un");
			String PW = flib.toReadDatFromPropFiles("pw");
			
			// Reading Data from Excel Sheet
			String campName = elib.toReadDataFromExcel("Campaign", 1, 0);
			String tarSize = elib.toReadDataFromExcel("Campaign", 1, 1);
			
			// Get the Date
			String reqDate = jlib.toGetRequiredDate(30);
			
			WebDriver driver = null;
			if (BROWSER.equals("chrome")) {
				ChromeOptions options = new ChromeOptions();
				Map<String, Object> prefs = new HashMap<>();
				prefs.put("profile.password_manager_leak_detection", false);
				options.setExperimentalOption("prefs", prefs);
				driver = new ChromeDriver(options);
				} else if (BROWSER.equals("edge")) {
				// WebDriverManager.edgedriver().setup();
				driver = new EdgeDriver();
				} else {
				driver = new FirefoxDriver();
				}
			
				// Maximizing and entering the URL
			    driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      			driver.get(URL);
				driver.findElement(By.id("username")).sendKeys(UN);
				driver.findElement(By.id("inputPassword")).sendKeys(PW);
				driver.findElement(By.xpath("//button[text()='Sign In']")).click();

				driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
				driver.findElement(By.name("campaignName")).sendKeys(campName);
				driver.findElement(By.name("expectedCloseDate")).sendKeys(reqDate);
				WebElement size = driver.findElement(By.name("targetSize"));
				size.clear();
				size.sendKeys(tarSize);
				Thread.sleep(2000);

				driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();

				WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(ExpectedConditions.visibilityOf(toastmsg));
				
				String msg = toastmsg.getText();
				if (msg.contains(campName)) {
					System.out.println("Campaign Verified and created");
				} else {
					System.out.println("Campaign not verified");
				}
				Thread.sleep(1000);

				driver.findElement(By.xpath("//button[@aria-label='close']")).click();
				WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
				
				Actions act = new Actions(driver);
				act.moveToElement(icon).perform();
				WebElement logout = driver.findElement(By.xpath("//div[contains(text(),'Logout')]"));
				logout.click();
				Thread.sleep(1000);
				driver.quit();
	

}
}
