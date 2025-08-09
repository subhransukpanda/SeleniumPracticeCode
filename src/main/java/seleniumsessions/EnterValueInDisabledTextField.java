package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterValueInDisabledTextField {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("http://seleniumpractise.blogspot.com/2016/09/how-to-work-with-disable-textbox-or.html");
//
//		boolean flag = driver.findElement(By.id("pass")).isEnabled();
//		System.out.println(flag);
//		boolean flag1 = driver.findElement(By.id("pass")).isDisplayed();
//		System.out.println(flag1);
//		String disable_value = driver.findElement(By.id("pass")).getAttribute("disabled");
//		System.out.println(disable_value);
		
		By password = By.id("pass");
		System.out.println(checkElementIsDisabled(password));

	}
	
	public static boolean checkElementIsDisabled(By locator) {
		String disable_value = getElement(locator).getAttribute("disabled");
			if(disable_value.equals("true")) {
				return true;
			}else {
				return false;
			}
	}
	
	
	
	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

}
