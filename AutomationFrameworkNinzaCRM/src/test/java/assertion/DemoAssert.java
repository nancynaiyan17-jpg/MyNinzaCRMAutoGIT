package assertion;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class DemoAssert {
	@Test
	public void Demo()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		String expTitle ="Demo Web Shops";
		
		String actual_Title = driver.getTitle();
		
		//hard assert
		//Assert.assertEquals(actual_Title,expTitle);
		
		//soft assert
		SoftAssert asserts = new SoftAssert();
		asserts.assertEquals(actual_Title,expTitle);
		System.out.println("Navigated to Demo Web Shop");
		asserts.assertAll();
	}

}
