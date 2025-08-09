package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandle {

	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/try-it-free/");
		Thread.sleep(4000);

		By country = By.id("Form_getForm_Country");
//		WebElement country_ele = driver.findElement(country);
//
//		Select select = new Select(country_ele);
//		// select.selectByIndex(7);
//		// select.selectByVisibleText("Aruba");
//		select.selectByValue("Bahamas");
		//doSelectDropDownByIndex(country, 7);
		doSelectDropDownByVisibleText(country, "India");

	}

	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public static void doSelectDropDownByIndex(By locator, int index) {
		if (index < 0) {
			System.out.println("please pass the right (+ve) index");
			return;
		}
		Select select = new Select(getElement(locator));
		select.selectByIndex(index);

	}

	public static void doSelectDropDownByVisibleText(By locator, String Visibletext) {
		if (Visibletext == null) {
			System.out.println("Plaese pass the right visibletext and it  can not be null");
			return;
		}
		Select select = new Select(getElement(locator));
		select.selectByVisibleText(Visibletext);

	}

	public static void doSelectDropDownByValue(By locator, String Value) {
		if (Value == null) {
			System.out.println("Plaese pass the right visibletext and it  can not be null");
			return;
		}
		Select select = new Select(getElement(locator));
		select.selectByValue(Value);

	}

}
