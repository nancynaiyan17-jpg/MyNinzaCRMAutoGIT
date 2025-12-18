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
import com.comcast.crm.objectRepository.CreateProductPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;
import com.comcast.crm.objectRepository.ProductPage;

public class CreateProductRun {

	public static void main(String[] args) throws Throwable {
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
				String ProdName = elib.toReadDataFromExcel("Products", 1, 0);
				String Drop1 = elib.toReadDataFromExcel("Products", 1, 1);
				String Quan = elib.toReadDataFromExcel("Products", 1, 2);
				String Price = elib.toReadDataFromExcel("Products", 1, 3);
				String Drop2 = elib.toReadDataFromExcel("Products", 1, 4);
				
				// Random Number
				int ranNum = jlib.getRandomNumber();
				
				
				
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
				
				//Clicking on Product Link in Home Page
				HomePage hp = new HomePage(driver);
				hp.toclickonproduct();
				
				//Clicking on Product Link
				ProductPage cp = new ProductPage(driver);
				cp.getAddProd().click();
				
				//Capturing pid
				String pid = driver.getWindowHandle();
				
				//Creating Contact
				CreateProductPage cpp = new CreateProductPage(driver);
				cpp.createProductWithMandatoryDetails(ProdName, Drop2, Quan, Price, pid);
							
				// Verifying the toast Msg
				hp.verifyMsg(driver, ProdName);
				
				// Logging Out of the Application
				hp.logOut(driver);


	}

}
