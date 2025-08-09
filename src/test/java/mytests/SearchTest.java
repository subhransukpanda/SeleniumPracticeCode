package mytests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

	@DataProvider(name = "productData")
	public Object[][] searchProductData() {
		return new Object[][] { { "macbook", 3 }, { "imac", 1 }, { "samsung", 2 }, { "canon", 1 }, { "naveen", 0 } };
	}

	@Test(dataProvider = "productData")
	public void searchTest(String searchKey, int expSearchCount) {
		driver.findElement(By.name("search")).clear();
		driver.findElement(By.name("search")).sendKeys(searchKey);
		driver.findElement(By.cssSelector("div#search button")).click();

		String header = driver.findElement(By.cssSelector("div#content > h1")).getText();
		System.out.println(header);
		Assert.assertTrue(header.contains(searchKey));

		int actSearchCount = driver.findElements(By.cssSelector("div.product-layout")).size();
		System.out.println("count for " + searchKey + " : " + actSearchCount);
		Assert.assertEquals(actSearchCount, expSearchCount);
	}

}
