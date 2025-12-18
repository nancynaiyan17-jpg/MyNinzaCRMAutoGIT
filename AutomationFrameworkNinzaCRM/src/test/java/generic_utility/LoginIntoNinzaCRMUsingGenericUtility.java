package generic_utility;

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

public class LoginIntoNinzaCRMUsingGenericUtility {

	public static void main(String[] args) throws Throwable {
		//Creating Object
		FileUtility plib= new FileUtility();
		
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
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PW);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	

	}

}
