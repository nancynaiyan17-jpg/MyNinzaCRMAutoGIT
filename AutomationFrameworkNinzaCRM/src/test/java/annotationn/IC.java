package annotationn;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class IC {
	@Test(invocationCount = 1)
	public void createAcc() {
	Reporter.log("Created Acc",true);
	}
	@Test(invocationCount = 2)
	public void editAcc() {
	Reporter.log("Edited Acc",true);
	}
	@Test(invocationCount = 3)
	public void deleteAcc() {
	Reporter.log("Deleted Acc",true);
	}

}
