package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterTest {

	public static void main(String[] args) {

		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver = brUtil.launchBrowser("chrome");
		brUtil.enterUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		System.out.println(brUtil.getPageTitle());
		ElementUtil eleUtil = new ElementUtil(driver);

		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By email = By.id("input-email");
		By telePhone = By.id("input-telephone");
		By pass = By.id("input-password");
		By confPass = By.id("input-confirm");

		eleUtil.doSendKeys(firstName, "tom");
		eleUtil.doSendKeys(lastName, "jerry");
		eleUtil.doSendKeys(email, "tom@jerry.com");
		eleUtil.doSendKeys(telePhone, "12345");
		eleUtil.doSendKeys(pass, "tom123");
		eleUtil.doSendKeys(confPass, "tom123");

		brUtil.quitBrowser();

	}

}
