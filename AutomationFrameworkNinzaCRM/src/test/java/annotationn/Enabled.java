package annotationn;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
	@Test(enabled = true)
	public void createAcc() {
	Reporter.log("Created Acc", true);
	}
	@Test(enabled = false)
	public void editAcc() {
	Reporter.log("Edited Acc", true);
	}
	@Test(enabled = true)
	public void deleteAcc() {
	Reporter.log("Deleted Acc", true);
	}

}
