package com.comcast.crm.genericutility;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;

public class BaseClass {
	public WebDriver driver =null;
	public static WebDriver sdriver = null; //Listener purpose
	
	// Creating objects of Utilities
	public FileUtility flib = new FileUtility();
	public JavaUtility jlib = new JavaUtility();
	public Excel_Utility elib = new Excel_Utility();
	public WebDriverUtility wlib = new WebDriverUtility();
	
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforeSuite() {
		Reporter.log("Establishing DataBase connection",true);
	}

	@BeforeTest(groups = {"smoke","regression"})
	public void beforeTest() {
		Reporter.log("Pre Conditions",true);
	}
	
	@Parameters("browser")
	@BeforeClass(groups = {"smoke","regression"})
	public void beforeClass() throws Throwable {
		//Reading browser data from properties file
		String BROWSER = flib.toReadDatFromPropFiles("browser");
		//String BROWSER=Browser;
		
		//launching browser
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
		
		//Passing driver ref to static driver variable
		sdriver = driver;
		System.out.println("Browser Launched");
	}

	@BeforeMethod(groups = {"smoke","regression"})
	public void beforeMethod() throws Throwable {
		//reading data from properties file
		String URL = flib.toReadDatFromPropFiles("url");
		String UN = flib.toReadDatFromPropFiles("un");
		String PW = flib.toReadDatFromPropFiles("pw");
		
		//maximizing window
		wlib.toMaximize(driver);
				
		//wait
		wlib.waitForPageToLoad(driver);
		
		//navigating to app
		driver.get(URL);
		
		//login into app by creating LoginPage Object
		LoginPage lp = new LoginPage(driver);
		lp.getUsertf().sendKeys(UN);
		lp.getPwtf().sendKeys(PW);
		lp.getLoginbtn().click();
		System.out.println("Login done");
		//lp.LoginToApp(UN, PW);
		//Reporter.log("Login Done",true);
	}

	@AfterMethod(groups = {"smoke","regression"})
	public void afterMethod() throws Throwable {
		//logout from app by creating HomePage Object
		HomePage hp = new HomePage(driver);
		hp.getUsericonlogo().click();
		hp.getLogoutbtn().click();
		//hp .logOut(driver);
		//Reporter.log("Logout Done",true);
	}

	@AfterClass(groups = {"smoke","regression"})
	public void AfterClass() {
		//quit the browser
		driver.quit();
		Reporter.log("Closing Browser",true);
	}

	@AfterTest(groups = {"smoke","regression"})
	public void afterTest() {
		Reporter.log("Post Condition",true);
	}

	@AfterSuite(groups = {"smoke","regression"})
	public void afterSuite() {
		Reporter.log("Disconnect DB",true);
	}


}
