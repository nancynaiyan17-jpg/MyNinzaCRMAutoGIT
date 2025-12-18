package ninzaCRMpractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class CreateCampaignUsingExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException{
		String Path = "./src/test/resources/Excel.xlsx";
		FileInputStream fis = new FileInputStream(Path);
		Workbook wb = WorkbookFactory.create(fis);
		String URL = wb.getSheet("LOGIN").getRow(1).getCell(0).getStringCellValue();
		String UN = wb.getSheet("LOGIN").getRow(1).getCell(1).getStringCellValue();
		String PWD = wb.getSheet("LOGIN").getRow(1).getCell(2).getStringCellValue();
		String CAMPNAME = wb.getSheet("CAMPAIGN").getRow(1).getCell(0).getStringCellValue();
	    String TARGETSIZE = wb.getSheet("CAMPAIGN").getRow(1).getCell(1).getStringCellValue();
		
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PWD);
		driver.findElement(By.xpath("//button[.='Sign In']")).click();
		driver.findElement(By.xpath("//span[.='Create Campaign']")).click();
		driver.findElement(By.xpath("//span[.='Create Campaign']")).sendKeys(CAMPNAME);
		WebElement TS = driver.findElement(By.name("targetSize"));
		TS.clear();
		TS.sendKeys(TARGETSIZE);
		
		driver.findElement(By.xpath("//button[.='Create Campaign']")).click();
		
		
		
		

	}

}
