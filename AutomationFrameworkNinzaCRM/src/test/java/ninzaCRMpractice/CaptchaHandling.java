package ninzaCRMpractice;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CaptchaHandling {
	public static void main(String[] args) throws Throwable {
		// Creating and adding Chrome Options
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.irctc.co.in/nget/train-search");
		WebElement okBtn = driver.findElement(By.xpath("//button[.='OK']"));
		WebDriverWait wait = new WebDriverWait(driver,
		Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(okBtn)).click();
		driver.findElement(By.partialLinkText("LOGIN")).click();
		WebElement cap =
		driver.findElement(By.xpath("//img[contains(@class,'captcha-img')]"));
		File temp = cap.getScreenshotAs(OutputType.FILE);
		File perm = new File("./ScreenShots/Captcha.png");
		FileHandler.copy(temp, perm);
		//Tesseract tess = new Tesseract();
	//	tess.setDatapath("C:\\\\Users\\\\Lenovo-QSP\\\\Downloads\\\\Tess4J-3.4.8-src\r\n"	+ "(2)\\\\Tess4J\\\\tessdata");
	//	String text = tess.doOCR(perm);
		//String captchaa = text.replaceAll(" ", "");
	//	System.out.println(captchaa);
	//	driver.findElement(By.id("captcha")).sendKeys(captchaa);
		}

}
