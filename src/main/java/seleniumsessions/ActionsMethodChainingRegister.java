package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMethodChainingRegister {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		WebElement fn = driver.findElement(By.id("input-firstname"));
		
		Actions act = new Actions(driver);
		act.sendKeys(fn, "subhransu")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("automation")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("test@test.com")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("12345678")			
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("test123")
			.sendKeys(Keys.TAB)
			.pause(1000)
			.sendKeys("test123").perform();
			
			
			
	}

}
