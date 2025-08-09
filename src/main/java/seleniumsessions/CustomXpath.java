package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomXpath {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://qa.mgurush.com/mGurush-Web/forwardLogin.htm");
		By e = By.xpath("//input[@name='Login']");
		driver.findElement(e).click();
		
		
		

	}

}
