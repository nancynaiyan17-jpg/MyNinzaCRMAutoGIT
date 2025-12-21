package testng;

import org.testng.annotations.Test;

import com.comcast.crm.genericutility.BaseClass;
import com.comcast.crm.genericutility.WebDriverUtility;
import com.comcast.crm.objectRepository.ContactPage;
import com.comcast.crm.objectRepository.CreateContactPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.SelectCampaignPage;

public class CreateContactTest extends BaseClass {
	
	@Test(groups = "smoke")
	
	public void createContactWithMandatoryDetails() throws Throwable {

		//Git Conflict
	
		// Random Number
	 int ranNum = jlib.getRandomNumber();
	
	 // 10 digit Num
	 String tenRanNum = jlib.getTenDigitRandomNumber() + "";
	
	 // Reading Data from Excel Sheet
	 String orgName = elib.toReadDataFromExcel("Contact", 1, 0) + ranNum;
	 String title = elib.toReadDataFromExcel("Contact", 1, 1);
	// String dep = elib.toReadDataFromExcel("Contact", 1, 2);
	// String ofcPhon = elib.toReadDataFromExcel("Contact", 1, 3);
	 String contNam = elib.toReadDataFromExcel("Contact", 1, 4);
	 // String mobi = elib.toReadDataFromExcel("Contact", 1, 5);
	// String email = elib.toReadDataFromExcel("Contact", 1, 6);
	 
	 // Creating object of homepage
	 HomePage hp = new HomePage (driver);
	 hp.getContactsLink().click();
	
	 ContactPage cp = new ContactPage(driver);
	 cp.getCreContBtn().click();
	 String pid = driver.getWindowHandle();
     System.out.println(driver.getTitle());
	 
     CreateContactPage ccp = new CreateContactPage(driver);
	 ccp.createContactWithMandatory(orgName, title, contNam, tenRanNum);
	 //ccp.getPlusIcon().click();
	// switch driver control to child window
	
	 WebDriverUtility wlib = new WebDriverUtility();
	 wlib.switchToChildWindow(driver);
	 Thread.sleep(1000);
	 System.out.println(driver.getTitle());
	
	 SelectCampaignPage scp = new SelectCampaignPage(driver);
	 scp.getSelBtn().click();
	 wlib.switchToParentWindow(driver, pid);
	 ccp.getCreConBtn().click();
	 // Verify the toast msg
	 hp.verifyMsg(driver, contNam);
	 } 

}

