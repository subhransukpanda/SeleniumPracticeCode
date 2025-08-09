package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysWithNull {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
	    driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By firstName = By.id("input-firstname");
		//driver.findElement(firstName).sendKeys(null);   //IllegalArgumentException : Keys to send should be a not null CharSequence
		
		
		String fn = "subhransu";
		StringBuilder mn = new StringBuilder("kumar");
		StringBuffer ln = new StringBuffer("panda");
		driver.findElement(firstName).sendKeys(fn,mn,ln);
		
	}

}
