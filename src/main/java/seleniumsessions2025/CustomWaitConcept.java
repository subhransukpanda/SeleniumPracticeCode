package seleniumsessions2025;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomWaitConcept {
	static WebDriver driver;
	public static void main(String[] args) {
        driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		By email = By.id("input-email");
		retryingElement(email, 5).sendKeys("example@automation.com");
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static WebElement retryingElement(By locator, int timeOut) {
		WebElement element = null;
		int attempts = 0;
		while(attempts < timeOut) {
		try {	
			element=getElement(locator);
			System.out.println("Element is found..."+locator+"in "+attempts+" attempts");
			break;
		}catch(NoSuchElementException e) {
			System.out.println("Element: "+locator+" is not found in attempt: "+attempts);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}			
		}
		attempts++;
		}
		if(element==null) {
			System.out.println("Timeout is done,could not find element: "+locator);
		}
		return element;
	}
	

}
