package objectrepo;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.genericutility.FileUtility;
import com.comcast.crm.genericutility.WebDriverUtility;
import com.comcast.crm.objectRepository.LoginPage;



public class LoginPageRun {

	public static void main(String[] args) throws Throwable {
		//Creating Object
				FileUtility plib= new FileUtility();
				WebDriverUtility wlib = new WebDriverUtility();
				
				//Reading the data from property file
				String BROWSER = plib.toReadDatFromPropFiles("browser");
				String URL = plib.toReadDatFromPropFiles("url");
				String UN = plib.toReadDatFromPropFiles("un");
				String PW = plib.toReadDatFromPropFiles("pw");
				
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
				
				//Maximizing and entering the URL
				wlib.toMaximize(driver);
				wlib.waitForPageToLoad(driver);
				driver.get(URL);
				
				//Logging In using Properties File & POM
				LoginPage lp = new LoginPage(driver);
				lp.LoginToApp(UN, PW);

	}

}
