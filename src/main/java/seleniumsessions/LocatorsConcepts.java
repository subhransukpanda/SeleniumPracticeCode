package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcepts {
	
	static WebDriver driver;

	public static void main(String[] args) {
				
		//create web element + perform action (click,sendkeys,gettext,isdispayed)
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		//1
//		driver.findElement(By.id("input-email")).sendKeys("test123@test.com");
//		driver.findElement(By.id("input-password")).sendKeys("test#1234");
		
		//2
//		WebElement emailId = driver.findElement(By.id("input-email"));
//		WebElement password = driver.findElement(By.id("input-password"));
//		
//		emailId.sendKeys("test123@test.com");
//		password.sendKeys("test#1234");
		
		//3. By locator
//		By email_id = By.id("input-email");
//		By pass_id = By.id("input-password");
//		
//		WebElement emailId = driver.findElement(email_id);
//		WebElement password = driver.findElement(pass_id);
//		
//		emailId.sendKeys("test123@test.com");
//		password.sendKeys("test#1234");
		
		//4.By Locator with WebElememnt generic method	
//		By email_id = By.id("input-email");
//		By pass_id = By.id("input-password");
//		
//		getElement(email_id).sendKeys("test123@test.com");
//		getElement(pass_id).sendKeys("test#1234");
		
		//5.By Locator with WebElememnt and action generic  method	
		
//		By email_id = By.id("input-email");
//		By pass_id = By.id("input-password");
//		
//		doSendKeys(email_id, "test123@test.com");
//		doSendKeys(pass_id, "test#1234");
		
		//6. .By Locator with WebElememnt and action generic  method in Utility class
		
		By email_id = By.id("input-email");
		By pass_id = By.id("input-password");
		
		ElementUtil elUtil = new ElementUtil(driver);
		elUtil.doSendKeys(email_id, "test123@test.com");
		elUtil.doSendKeys(pass_id, "test#1234");
		
		//7. .By Locator with WebElememnt and action generic  method in Utility class
		// by using BrowserUtil and ElementUtil class
	}
	
	public static WebElement getElement(By locator) {
		
		 return driver.findElement(locator);
	}
	public static void doSendKeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}

}
