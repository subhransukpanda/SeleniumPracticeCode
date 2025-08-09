package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchText {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		By search = By.name("q");
		By suggList = By.xpath("//ul[@role='listbox']/li//div[@role='presentation' and @class='wM6W7d']/span");
		doSearch(search, suggList, "naveen automation labs", "youtube");
		
		
	}
	
	public static void doSearch(By searchlocator,By searchSuggLocator,String searchKey, String suggName) throws InterruptedException {
		driver.findElement(searchlocator).sendKeys(searchKey);
		Thread.sleep(4000);		
		List<WebElement> suggList = driver.findElements(searchSuggLocator);		
		System.out.println("Number of suggestions = "+suggList.size());		
		for(WebElement e : suggList) {
			String text = e.getText();
			System.out.println(text);
				if(text.contains(suggName)) {
					e.click();
					break;
				}
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	

}
