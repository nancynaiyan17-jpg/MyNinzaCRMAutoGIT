package testng;

import org.testng.annotations.Test;

import com.comcast.crm.genericutility.BaseClass;
import com.comcast.crm.genericutility.Excel_Utility;
import com.comcast.crm.objectRepository.CreateCampaignPage;
import com.comcast.crm.objectRepository.HomePage;

public class CreateCampaignUsingBaseClass extends BaseClass {
	
	@Test(priority = 0, groups = "smoke")
     public void createCampaignWithMandatoryDetails() throws Throwable {
		
		// Creating objects of Utilities
		//Excel_Utility elib = new Excel_Utility();
					
		// Reading Data from Excel Sheet
		String campName = elib.toReadDataFromExcel("CAMPAIGN", 1, 0);
		String tarSize = elib.toReadDataFromExcel("CAMPAIGN", 1, 1);		
					
		// Clicking on the create Campaign Button in the home page
		HomePage hp = new HomePage(driver);
		hp.getCreateCampaignBtn().click();
					
					
		// Creating the object of CreateCampaign page and Creating a campaign with mandatory Fields
		CreateCampaignPage cp = new CreateCampaignPage(driver);
		cp.createCampaignWithMandatoryDetails(campName, tarSize);
					
		// Verify the toast msg
		hp.verifyMsg(driver, campName);
					
	}
	
	@Test(priority = 1, groups="regression")
	public void createCampaignWithExpectedCloseDate() throws Throwable {
	
	// Reading Data from Excel Sheet
	 String campName = elib.toReadDataFromExcel("CAMPAIGN", 1, 0);
	 String tarSize = elib.toReadDataFromExcel("CAMPAIGN", 1, 1);
	
	 // Get the Date
	 String reqDate = jlib.toGetRequiredDate(30);
	
	 // Clicking on the create Campaign Button in the home page
	  HomePage hp = new HomePage(driver);
	 hp.getCreateCampaignBtn().click();
	
	 // Creating the object of CreateCampaign page and Creating a campaign with
	 // Mandatory Fields
	 CreateCampaignPage cp = new CreateCampaignPage(driver);
	 cp.createCampaignWithCloseDate(campName, tarSize, reqDate);
	
	 // Verify the toast msg
	 hp.verifyMsg(driver, campName);
	 } 


}
