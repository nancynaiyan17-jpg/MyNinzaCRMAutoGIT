package annotationn;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority = 1)
	public void createAcc() {
	Reporter.log("Created Acc",true);
	}
	@Test(priority = 2)
	public void editAcc() {
	Reporter.log("Edited Acc",true);
	}
	@Test(priority = 3)
	public void deleteAcc() {
	Reporter.log("Deleted Acc",true);
	}

}
