package seleniumsessions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PseudoElementHandle {
	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		
//		String script = "return window.getComputedStyle(document.querySelector(\"label[for='input-firstname']\"),'::before').getPropertyValue('content')";
//		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		
//		String text = js.executeScript(script).toString();
//		System.out.println(text);
//		if(text.contains("*")) {
//			System.out.println("element is a mandatory");
//		}
		
		boolean flag = checkEleIsMandatory("input-firstname");
		System.out.println(flag);
	}
	
	public static boolean checkEleIsMandatory(String text) {
String script = "return window.getComputedStyle(document.querySelector(\"label[for='"+text+"']\"),'::before').getPropertyValue('content')";
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		String mandatoryText = js.executeScript(script).toString();
		System.out.println(mandatoryText);
		if(mandatoryText.contains("*")) {
			System.out.println("element is a mandatory");
			return true;
		}else {
			System.out.println("element is not mandatory");
			return false;
		}
	}
	
	
	

}
