package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NoSuchElementExceptionConcepts {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");

		By forgotPass = By.linkText("Forgotten Password11");
		try {
			driver.findElement(forgotPass);
		} catch (NoSuchElementException e) {

			System.out.println("getting element exception....check your locator again");
			e.printStackTrace();

		}
		System.out.println(driver.getTitle());

	}
}
