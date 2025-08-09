package testngsessions;

import org.testng.annotations.Test;

public class DependsOnMethodConcept {

	@Test()
	public void loginTest() {
		System.out.println("loginTest");
		int i = 9/0;
	}
	@Test(dependsOnMethods = "loginTest")
	public void appSearchTest() {
		System.out.println("appSearchTest");
	}
	@Test(dependsOnMethods = "appSearchTest")
	public void selectTest() {
		System.out.println("selectTest");
	}
	
}
