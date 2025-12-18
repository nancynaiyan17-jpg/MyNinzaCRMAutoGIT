package ninzaCRMpractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginNinzaCRMUsingPropertiesFile {

	public static void main(String[] args) throws IOException {
		String path = "./src/test/resources/commondataninza";
		FileInputStream fis = new FileInputStream(path);
		Properties p = new Properties();
		p.load(fis);
		String URL = p.getProperty("url");
		String UN = p.getProperty("un");
		String PWD = p.getProperty("pwd");
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PWD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.close();
	}

}
