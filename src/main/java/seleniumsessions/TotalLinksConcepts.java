package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinksConcepts {

	public static void main(String[] args) {

		// open any url
		// get the count of links on the page
		// print the text of each link on the console
		// igonore blank spaces

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");

		By links = By.tagName("a");
		List<WebElement> linksList = driver.findElements(links);
		int linksCount = linksList.size();
		System.out.println("Total number of links : " + linksCount);

//		for (int i = 0; i < linksCount; i++) {
//			String linksText = linksList.get(i).getText();
//			if (!linksText.isEmpty()) {
//				System.out.println(linksText);
//			}
//		}
		
		int count = 0;
		for(WebElement e : linksList) {
			String linksText = e.getText();
				if(!linksText.isEmpty()) {
					System.out.println(count+" : "+linksText);
				}
				count++;
		}

	}

}
