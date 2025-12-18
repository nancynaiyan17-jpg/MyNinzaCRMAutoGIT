package ddt;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LoginNinzaAppUsingJson {

	public static void main(String[] args) throws IOException, ParseException {
		FileReader fir = new FileReader("./src/test/resources/commondata.json");
		JSONParser jparse = new JSONParser();
		Object javaObj = jparse.parse(fir);
		JSONObject obj = (JSONObject)javaObj;
		Object BROWSER = obj.get("browser").toString();
		 String URL = obj.get("url").toString();
		 String UN = obj.get("un").toString();
		 String PWD = obj.get("pwd").toString();
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(UN);
		System.out.println(PWD); 
		WebDriver driver = null;
		if (BROWSER.equals("edge")) {
		driver = new EdgeDriver();
		} else if (BROWSER.equals("chrome")) {
		driver = new ChromeDriver();
		} else {
		driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PWD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();

	}

}
