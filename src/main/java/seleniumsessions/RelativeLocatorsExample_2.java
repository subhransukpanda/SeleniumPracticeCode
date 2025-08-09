package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.util.List;

public class RelativeLocatorsExample_2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/xpath-practice-page/");
		Thread.sleep(2000);
		
		WebElement ele = driver.findElement(By.linkText("Joe.Root"));
		
		//click on check box left to Joe Root
		driver.findElement(with(By.tagName("input")).toLeftOf(ele)).click();
		
		//get Username above Joe Root
		String aboveUserName = driver.findElement(with(By.tagName("a")).above(ele)).getText();
		System.out.println(aboveUserName);
		
		//get Username below Joe Root
	    String belowUserName = driver.findElement(with(By.tagName("a")).below(ele)).getText();
	    System.out.println(belowUserName);
		
		//get right side info
	    List<WebElement> infoList = driver
	    								.findElements(with(By.xpath("//a[text()='Joe.Root']/parent::td/following-sibling::td"))
	    										.toRightOf(ele));
	    System.out.println(infoList.size());
	    
	    for(WebElement e : infoList) {
	    	System.out.println(e.getText());
	    }
	    

	}

}
