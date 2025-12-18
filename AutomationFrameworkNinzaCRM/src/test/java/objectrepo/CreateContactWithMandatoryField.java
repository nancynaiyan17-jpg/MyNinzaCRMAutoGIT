package objectrepo;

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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.genericutility.Excel_Utility;
import com.comcast.crm.genericutility.FileUtility;
import com.comcast.crm.genericutility.JavaUtility;
import com.comcast.crm.genericutility.WebDriverUtility;
import com.comcast.crm.objectRepository.ContactPage;
import com.comcast.crm.objectRepository.CreateContactPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;

public class CreateContactWithMandatoryField {

	public static void main(String[] args) throws Throwable {
		//Creating objects of Utilities
				FileUtility flib = new FileUtility();
		        Excel_Utility elib = new Excel_Utility();
		        JavaUtility jlib = new JavaUtility();
		        WebDriverUtility wlib = new WebDriverUtility();
		        
		        //Reading data from properties file
		        String BROWSER = flib.toReadDatFromPropFiles("browser");
		        String URL = flib.toReadDatFromPropFiles("url");
		        String UN = flib.toReadDatFromPropFiles("un");
		        String PW = flib.toReadDatFromPropFiles("pw");
		        
		        //Reading data from excel sheet
		        String orgName = elib.toReadDataFromExcel("Contact",1,0 );
		        String title = elib.toReadDataFromExcel("Contact",1,1);
		        String dep = elib.toReadDataFromExcel("Contact",1,2);
		        String ofcPhon = elib.toReadDataFromExcel("Contact",1,3);
		        String contNam = elib.toReadDataFromExcel("Contact",1,4);
		        String mobi = elib.toReadDataFromExcel("Contact",1,5);
		        String email = elib.toReadDataFromExcel("Contact",1,6);
		        
		        //Random Number
		        int ranNum = jlib.getRandomNumber();
		        
		        //10 digit Num
		        long tenRanNum = jlib.getTenDigitRandomNumber();
		        
		        WebDriver driver = null;

				if (BROWSER.equals("edge")) {
					driver = new EdgeDriver();
				} else if (BROWSER.equals("chrome")) {
					ChromeOptions options = new ChromeOptions();
					Map<String, Object> prefs = new HashMap<>();
					prefs.put("profile.password_manager_leak_detection", false);
					options.setExperimentalOption("prefs", prefs);
					driver = new ChromeDriver(options);
				} else {
					driver = new FirefoxDriver();
				}
				
				wlib.toMaximize(driver);
				wlib.waitForPageToLoad(driver);
				driver.get(URL);
				
				//Login using Properties File
				LoginPage lp = new LoginPage(driver);
				lp.LoginToApp(UN, PW);
				
				//Clicking on Contact Link in home page
				HomePage hp = new HomePage(driver);
				hp.toclickoncontact();
		
				
				//Clicking on contact Link
				ContactPage cp = new ContactPage(driver);
				cp.getCreContBtn().click();
				
				//Capturing pid
				String pid = driver.getWindowHandle();
				
				//Creating Contact
				CreateContactPage ccp = new CreateContactPage(driver);
				ccp.createContactWithMandatory(orgName, title, contNam, pid);
				
				//switching the driver control to child window
				wlib.switchToChildWindow(driver);
				driver.findElement(By.xpath("//button[contains(@onclick,'CAM00001')]")).click();
				
				//switching back to parent window
				wlib.switchToParentWindow(driver, pid);
				
				driver.findElement(By.xpath("//button[.='Create Contact']")).click();		
						
				// Verifying the toast Msg
				hp.verifyMsg(driver, contNam);
				
				// Logging Out of the Application
				hp.logOut(driver);

	}

}
