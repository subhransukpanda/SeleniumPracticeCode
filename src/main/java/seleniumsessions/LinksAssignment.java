package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinksAssignment {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		List<WebElement> linksList = driver.findElements(By.xpath("//div[@class='list-group']/a"));
		System.out.println("toatl numer of links = "+linksList.size());
		for(WebElement e : linksList) {
			String linksText = e.getText();
			System.out.println(linksText);
				if(linksText.equals("Order History")) {
					e.click();
					break;
				}
		}
		
		
		
		

	}

}
