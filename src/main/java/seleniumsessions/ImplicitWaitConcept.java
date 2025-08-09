package seleniumsessions;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWaitConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//implicitly wait--->Global wait
		//applicable for all the webElements by default
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.name("username")).sendKeys("admin");
		
		//can change wait for Home page
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//not applicable for Non WebElements---title, url, alerts
		
	}

}
