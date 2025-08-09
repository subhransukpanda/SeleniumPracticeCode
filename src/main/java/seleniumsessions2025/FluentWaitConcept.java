package seleniumsessions2025;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitConcept {
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get(null);
		By locator =By.id("id");
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                               .withTimeout(Duration.ofSeconds(10))
                               .pollingEvery(Duration.ofSeconds(2))
                               .ignoring(NoSuchElementException.class)
                               .withMessage("----time out is done-----Element is not available:");
		WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(null));
		
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele1 = wait1.pollingEvery(Duration.ofSeconds(2))
             .ignoring(NoSuchElementException.class)
             .withMessage("Timeout is done--Element is not available---")
             .until(ExpectedConditions.presenceOfElementLocated(locator));
		ele1.click();
             
	}
	
	public static WebElement waitForElementPresenceWithFluentWait(By locator, int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				               .withTimeout(Duration.ofSeconds(timeOut))
				               .pollingEvery(Duration.ofSeconds(pollingTime))
				               .ignoring(NoSuchElementException.class)
				               .withMessage("-----time out done---element is na : "+locator);
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
				               
	}
	public static WebElement waitForElementVisibleWithFluentWait(By locator, int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver) 
			                    .withTimeout(Duration.ofSeconds(timeOut))
			                    .pollingEvery(Duration.ofSeconds(pollingTime))
			                    .ignoring(NoSuchElementException.class)
			                    .withMessage("timeout is done---element is not available..."+ locator);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		}
	
	public static Alert waitForAlertWithFluentWait(int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				               .withTimeout(Duration.ofSeconds(timeOut))
				               .pollingEvery(Duration.ofSeconds(pollingTime))
				               .ignoring(NoAlertPresentException.class)
				               .withMessage("---Alert not present---");
		return wait.until(ExpectedConditions.alertIsPresent());
			
		
	}
	
	public static void waitForFrameWithFluentWaint(String nameOrId, int timeOut, int pollingTiem) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				               .withTimeout(Duration.ofSeconds(timeOut))
				               .pollingEvery(Duration.ofSeconds(pollingTiem))
				               .ignoring(NoSuchFrameException.class)
				               .withMessage("---timeout is done---Frame not available with : "+nameOrId);
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameOrId));
	}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	


