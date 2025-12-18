package annotationn;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMthds {
	@Test()
	public void createAcc() {
	Reporter.log("Created Acc", true);
	}
	@Test(dependsOnMethods = "createAcc")
	public void editAcc() {
	Reporter.log("Edited Acc", true);
	}
	@Test(dependsOnMethods = "createAcc")
	public void deleteAcc() {
	Reporter.log("Deleted Acc", true);
	}

}
