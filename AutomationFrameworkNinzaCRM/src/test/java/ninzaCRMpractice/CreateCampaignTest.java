package ninzaCRMpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class CreateCampaignTest {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
        driver.findElement(By.xpath("//span[.='Create Campaign']")).click();
        driver.findElement(By.name("campaignName")).sendKeys("Campaign");
        WebElement ele = driver.findElement(By.name("targetSize"));
        ele.clear();
        ele.sendKeys("1");
        driver.findElement(By.xpath("//button[.='Create Campaign']")).click();
        }

}
