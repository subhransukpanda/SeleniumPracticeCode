package testngsessions;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNgBasics {

	@BeforeSuite
	public void connectWithDB() {
		System.out.println("BS----connectWithDB");
	}

	@BeforeTest
	public void createUser() {
		System.out.println("BT-------createUser");
	}

	@BeforeClass
	public void launchBrowser() {
		System.out.println("BC-----launchBrowser");
	}

	@BeforeMethod
	public void lognToApp() {
		System.out.println("BM--------lognToApp");
	}

	@Test
	public void searchTest() {
		System.out.println("searchTest");
		Assert.assertEquals("Google", "Google");
	}

	@Test
	public void cartTest() {
		System.out.println("cartTest");
		Assert.assertEquals("mackbook", "mackbook");
	}

	@Test
	public void orderTest() {
		System.out.println("orderTest");
		Assert.assertEquals(1000, 1000);
	}

	@AfterMethod
	public void logOut() {
		System.out.println("AM------logOut");
	}

	@AfterClass
	public void closeBrowser() {
		System.out.println("AC------closeBrowser");
	}

	@AfterTest
	public void deleteUser() {
		System.out.println("AT----------deleteUser");
	}

	@AfterSuite
	public void disconnectWithDB() {
		System.out.println("AS-----------disconnectWithDB");
	}

}
