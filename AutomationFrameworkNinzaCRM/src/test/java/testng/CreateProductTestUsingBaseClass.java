package testng;

import org.testng.annotations.Test;

import com.comcast.crm.genericutility.BaseClass;
import com.comcast.crm.objectRepository.CreateProductPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.ProductPage;

public class CreateProductTestUsingBaseClass extends BaseClass {
	@Test(priority = 0,groups = "smoke")
	public void createProductWithMandatoryDetails() throws Throwable {
		int ranNum = jlib.getRandomNumber();
		// Reading Data from Excel Sheet
		String ProdName = elib.toReadDataFromExcel("Product", 1, 0) +
		ranNum;
		String Drop1 = elib.toReadDataFromExcel("Product", 1, 1);
		String Quan = elib.toReadDataFromExcel("Product", 1, 2);
		String Price = elib.toReadDataFromExcel("Product", 1, 3);
		String Drop2 = elib.toReadDataFromExcel("Product", 1, 4);
		// Clicking on the create Campaign Button in the home page
		HomePage hp = new HomePage(driver);
		hp.getProductsLink().click();
		ProductPage pp = new ProductPage(driver);
		pp.getAddProd().click();
		// Creating the object of CreateCampaign page and Creating a campaign with
		// Mandatory Fields
		CreateProductPage cpp = new CreateProductPage(driver);
		cpp.createProductWithMandatoryDetails(ProdName, Drop1, Quan, Price,
		Drop2);
		// Verify the toast msg
		hp.verifyMsg(driver, ProdName);
		}
	

}
