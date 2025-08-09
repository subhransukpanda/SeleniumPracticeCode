package testngsessions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class InvocationCountConcept {

	@Test(invocationCount = 10, priority = 1)
	public void searchTest() {
		System.out.println("searchTest");
		Assert.assertEquals("Google", "Google");
	}
	
	@Test(priority = 2)
	public void cartTest() {
		System.out.println("cartTest");
		Assert.assertEquals("mackbook", "mackbook");
	}
}
