package testng;

import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoDataProvider {
	@Test(dataProvider = "LoginDetails")
	
	public void login(String un, String pw)
	{
		Reporter.log(un + "======" + pw,true);
	}
	
	@DataProvider
	public Object[][] LoginDetails() {
	 Object[][] rv = new Object[3][2];
	
	rv[0][0] = "abc";
	rv[0][1] = "123";
	rv[1][0] = "def";
	rv[1][1] = "456";
	rv[2][0] = "ghki";
	rv[2][1] = "453";
	
	return rv;
	

}
}
