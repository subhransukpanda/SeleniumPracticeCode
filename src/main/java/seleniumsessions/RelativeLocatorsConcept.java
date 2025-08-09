package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.with;


public class RelativeLocatorsConcept {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		Thread.sleep(3000);
		
		WebElement fn = driver.findElement(By.xpath("//label[text()='First Name']"));
		driver.findElement(with(By.id("input-firstname")).toRightOf(fn)).sendKeys("Testing");
		
		WebElement ln = driver.findElement(By.xpath("//label[text()='Last Name']"));
		driver.findElement(with(By.id("input-lastname")).toRightOf(ln)).sendKeys("automation");
		Thread.sleep(3000);
		
		WebElement radioBtn = driver.findElement(By.xpath("//input[@value='0']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(radioBtn)).click();
		Thread.sleep(3000);
		
		WebElement privacyPolicy = driver.findElement(By.xpath("//b[text()='Privacy Policy']"));
		driver.findElement(with(By.tagName("input")).toRightOf(privacyPolicy)).click();
		
		
				
		
		
		
		
		

	}

}
