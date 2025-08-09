package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementRefExceptionConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		WebElement username = driver.findElement(By.id("input-email"));
		username.sendKeys("Testing");
		
		driver.navigate().refresh();
		
		username = driver.findElement(By.id("input-email"));
		username.sendKeys("Automation Testing");
	}

}
