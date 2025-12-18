package ninzaCRMpractice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Cookies {
	public static void main(String[] args) {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-cookies");
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		Set<Cookie> cookies = driver.manage().getCookies();
		for (Cookie cookie : cookies) {
		System.out.println("Cookie Name =" + cookie.getName() + "\t" +
		cookie.getValue());
		}
		driver.manage().deleteAllCookies();
		if (driver.manage().getCookies().isEmpty()) {
		System.out.println("Cookies Cleared");
		}
		else {
		System.out.println("Cookies Not Cleared");
		}
		Set<Cookie> cookies2 = driver.manage().getCookies();
		for (Cookie cookie : cookies2) {
		System.out.println("Cookie Name =" + cookie.getName() + "\t" +
		cookie.getValue());
		}
		//driver.quit();
		}
}
