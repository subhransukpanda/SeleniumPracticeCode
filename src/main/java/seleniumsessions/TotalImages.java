package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalImages {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		By images = By.tagName("img");
		List<WebElement> imagesList = driver.findElements(images);
		System.out.println("Total number of images : "+imagesList.size());
		
		for(WebElement e : imagesList) {
			String srcValue = e.getAttribute("src");
		    String altValue = e.getAttribute("alt");
		    System.out.println(srcValue+" : "+altValue);
		    
		}
		
		
		
		
	}

}
