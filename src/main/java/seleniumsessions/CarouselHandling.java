package seleniumsessions;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CarouselHandling {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.noon.com/uae-en/");
		
		String xpath = "//h2[text()='Recommended for you']/../../following-sibling::div//div[@data-qa='product-name']";
		String next_xpath = "//h2[text()='Recommended for you']/../../following-sibling::div//div[contains(@class,'swiper-button-next')]";
		List<WebElement> prodList = driver.findElements(By.xpath(xpath));
		
		Set<String> prodSet = new HashSet<String>();
		//HashSet--No Order
		//TreeSet--Alphabetical order
		//LinkedHashSet--with order
		
		while(!driver.findElement(By.xpath(next_xpath)).getAttribute("class").contains("swiper-button-disabled")) {
			
			for(WebElement e : prodList) {
				String title = e.getAttribute("title");
				prodSet.add(title);
			}
			
			driver.findElement(By.xpath(next_xpath)).click();
		}
		
		for(String e : prodSet) {
	       System.out.println(e);
		}
	}

}
