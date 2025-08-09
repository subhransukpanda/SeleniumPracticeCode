package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframesHandle {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-scenario/");
		Thread.sleep(2000);
		
		driver.switchTo().frame("pact1");
		driver.findElement(By.id("inp_val")).sendKeys("first crush");
		
		driver.switchTo().frame("pact2");
		driver.findElement(By.id("jex")).sendKeys("current crush");
		
		driver.switchTo().frame("pact3");
		driver.findElement(By.id("glaf")).sendKeys("destiny crush");
		
		driver.switchTo().parentFrame();
		driver.findElement(By.id("jex")).sendKeys("current crush---updated");
		
		driver.switchTo().parentFrame();
		driver.findElement(By.id("inp_val")).sendKeys("first crush---updated");
		
//		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		String headerText =	driver.findElement(By.tagName("h3")).getText();
		System.out.println(headerText);
	}

}
