package mytests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHRMTest extends BaseTest{

	

	@Test(priority = 1)
	public void titleTest() {
		Assert.assertTrue(driver.getTitle().contains("OrangeHRM"));
	}

	@Test(priority = 2)
	public void urlTest() {
		Assert.assertTrue(driver.getCurrentUrl().contains("30-day-free-trial"));
	}

	

}
