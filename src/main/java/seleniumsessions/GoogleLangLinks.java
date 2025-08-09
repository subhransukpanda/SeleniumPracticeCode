package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleLangLinks {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		
		By langLinks = By.xpath("//div[@id='SIvCob']/a");
		clickOnElement(langLinks, "मराठी");

	}

	public static void clickOnElement(By locator, String linkText) {

		List<WebElement> linksList = driver.findElements(locator);

		System.out.println("Total number of links : " + linksList.size());

		for (WebElement e : linksList) {
			String text = e.getText();
			System.out.println(text);
			if (text.equals(linkText)) {
				e.click();
				break;
			}
		}

	}

}
