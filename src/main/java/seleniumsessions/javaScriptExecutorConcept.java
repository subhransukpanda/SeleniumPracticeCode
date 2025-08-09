package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javaScriptExecutorConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
		
//		js.executeScript("alert('this is my alert')");
		
//		String title = js.executeScript("return document.title").toString();
//		System.out.println(title);
		
		JavaScriptUtil jsUtil = new JavaScriptUtil(driver);
//		System.out.println(jsUtil.getTitleByJS());
//		
//		jsUtil.generateJSAlert("This is my alert");
		
//		String pageText = jsUtil.getPageInnerText();
//		System.out.println(pageText);
//		if(pageText.contains("Backup & Security")) {
//			System.out.println("PASS---Backup & Security");
//		}
		
		WebElement fn = driver.findElement(By.id("input-firstname"));
		//jsUtil.drawBorder(fn);
		jsUtil.flash(fn);
		fn.sendKeys("Automation");
		
		
		
		
	}

}
