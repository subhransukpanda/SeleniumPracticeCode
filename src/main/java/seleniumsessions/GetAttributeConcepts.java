package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeConcepts {
	static WebDriver driver;

	public static void main(String[] args) {
		
	    driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
		By firstName = By.id("input-firstname");
		By forgotPass = By.linkText("Forgotten Password");
		
//		String fn_Placholder = driver.findElement(firstName).getAttribute("placeholder");
//		System.out.println(fn_Placholder);
//		String forgot_href = driver.findElement(forgotPass).getAttribute("href");
//		System.out.println(forgot_href);
		
		By img = By.className("img-responsive");
		
//		WebElement imgEle = driver.findElement(img);
//		String img_src = imgEle.getAttribute("src");
//		String img_title = imgEle.getAttribute("title");
//		String img_alt = imgEle.getAttribute("alt");
//		
//		System.out.println(img_src);
//		System.out.println(img_title);
//		System.out.println(img_alt);
		
		String img_src = getElementAttribute(img, "src");
		String img_title = getElementAttribute(img, "title");	
		String img_alt = getElementAttribute(img, "alt");
		String fn_placeholder = getElementAttribute(firstName, "placeholder");
		String forgotpass_href = getElementAttribute(forgotPass, "href");
		
		System.out.println(img_src);
		System.out.println(img_title);
		System.out.println(img_alt);		
		System.out.println(fn_placeholder);
		System.out.println(forgotpass_href);
		
		
		
		
	}
	
	public static String getElementAttribute(By locator, String attrName) {
		return getElement(locator).getAttribute(attrName);
	}
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}


}
