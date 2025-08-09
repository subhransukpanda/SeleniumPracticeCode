package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DifferentLocators {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
//		driver.findElement(By.name("firstname")).sendKeys("Harry");
//		driver.findElement(By.name("lastname")).sendKeys("Potter");
//		driver.findElement(By.name("password")).sendKeys("harry@1123");
//		driver.findElement(By.xpath("//*[@id=\"input-email\"]")).sendKeys("harry@potter.com");
//		driver.findElement(By.xpath("//*[@id=\"input-telephone\"]")).sendKeys("123456");
		
		//xpath
//		By fn_xpath = By.xpath("//*[@id=\"input-firstname\"]");
//		By ln_xpath = By.xpath("//*[@id=\"input-lastname\"]");
//		By pass_xpath = By.xpath("//*[@id=\"input-password\"]");
//		By privacyPolicy = By.name("agree");
//		By continue_xpath = By.xpath("//*[@id=\"content\"]/form/div/div/input[2]");
//		
//		doSendKeys(fn_xpath, "Harry");
//		doSendKeys(ln_xpath, "potter");
//		doSendKeys(pass_xpath, "harry123");
//		doClick(privacyPolicy);
//		doClick(continue_xpath);
		
		//CSS Selector
//		driver.findElement(By.cssSelector("#input-email")).sendKeys("harry@potter.com");
//		driver.findElement(By.cssSelector("#input-telephone")).sendKeys("1234567");
//		driver.findElement(By.cssSelector("#content > form > div > div > input.btn.btn-primary")).click();
//		
		//linkTest
		
//		By deliverInfo_link = By.linkText("Delivery Information");
//		doClick(deliverInfo_link);
		
		//partial link text
		//Tag name
		String header = driver.findElement(By.tagName("h1")).getText();
		System.out.println(header);
		
		
		
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public static void doSendKeys(By locator,String value) {
		getElement(locator).sendKeys(value);
	}
	
	public static void doClick(By locator) {
		getElement(locator).click();
	}

}
