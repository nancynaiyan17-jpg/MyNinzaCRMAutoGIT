package listenerss;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcast.crm.genericutility.BaseClass;
import com.comcast.crm.genericutility.Excel_Utility;
import com.comcast.crm.genericutility.JavaUtility;
import com.comcast.crm.genericutility.WebDriverUtility;
import com.comcast.crm.objectRepository.CreateCampaignPage;
import com.comcast.crm.objectRepository.HomePage;

@Listeners(com.comcast.crm.listernersUtility.Listerners.class)
public class CampaignTest extends BaseClass {
	
	@Test(groups = "Smoke")
	public void createCampaignWithMandatory() throws Throwable {
	Excel_Utility elib = new Excel_Utility();
	JavaUtility jlib = new JavaUtility();
	WebDriverUtility wlib = new WebDriverUtility();
	// Read data from excel
	String campname = elib.toReadDataFromExcel("Campaign", 1, 2);
	String size = elib.toReadDataFromExcel("Campaign", 1, 3);
	int ran = jlib.getRandomNumber();
	String CampaignName=campname + ran;
	// click on create campaign button
	HomePage hp = new HomePage(driver);
	hp.getCreateCampaignBtn().click();
	// enter mandatory fields
	 CreateCampaignPage cp = new CreateCampaignPage(driver);
	cp.getNametf().sendKeys(CampaignName);
	cp.getSizetf().sendKeys(size);
	cp.getCreateCampaignbutton().click();
	// validation
	WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	wlib.waitForVisibilityOfElement(driver, toastmsg);
	String msg = toastmsg.getText();
	Assert.assertEquals(msg,"Campaign "+CampaignName+" Successfully ");
	driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}
	@Test(groups = "Regression")
	public void creatCampaignWithExpectedDate() throws InterruptedException,
	EncryptedDocumentException, IOException
	{
	Excel_Utility elib = new Excel_Utility();
	JavaUtility jlib = new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	// Read data from excel
	String campname = elib.toReadDataFromExcel("Campaign", 1, 2);
	String size = elib.toReadDataFromExcel("Campaign", 1, 3);
	int ran = jlib.getRandomNumber();
	String CampaignName=campname + ran;
	String expectedDate = jlib.toGetRequiredDate(30);
	// create campaign
	HomePage hp=new HomePage(driver);
	hp.getCreateCampaignBtn().click();
	CreateCampaignPage cp = new CreateCampaignPage(driver);
	cp.getNametf().sendKeys(CampaignName);
	cp.getSizetf().sendKeys(size);
	Thread.sleep(2000);
	wlib.passInput(driver,cp.getCloseDatetf(),jlib.toGetRequiredDate(30));
	cp.getCreateCampaignbutton().click();
	// validation
	wlib.waitForVisibilityOfElement(driver, hp.getVerifyToastMsg());
	String msg = hp.getVerifyToastMsg().getText();
	Assert.assertTrue(msg.contains(CampaignName));
	driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}
	@Test(groups = "Smoke")
	public void createCampaignWithStatus() throws Throwable{
	Excel_Utility elib = new Excel_Utility();
	JavaUtility jlib = new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	// Read data from excel
	String campname = elib.toReadDataFromExcel("Campaign", 1, 2);
	String size = elib.toReadDataFromExcel("Campaign", 1, 3);
	String status = elib.toReadDataFromExcel("Campaign", 1, 4);
	int ran = jlib.getRandomNumber();
	String CampaignName=campname + ran;
	// create campaign
	HomePage hp=new HomePage(driver);
	hp.getCreateCampaignBtn().click();
	 CreateCampaignPage cp = new CreateCampaignPage(driver);
	cp.getNametf().sendKeys(CampaignName);
	cp.getStatustf().sendKeys(status);
	cp.getSizetf().clear();
	cp.getSizetf().sendKeys(size);
	cp.getCreateCampaignbutton().click();
	// validation
	wlib.waitForVisibilityOfElement(driver, hp.getVerifyToastMsg());
	String msg = hp.getVerifyToastMsg().getText();
	Assert.assertTrue(msg.contains(CampaignName));
	driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}

}
