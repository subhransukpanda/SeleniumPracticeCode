package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FooterColumnCheck {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/orangehrm-30-day-trial/");
		Thread.sleep(5000);

		System.out.println(getFooterHeaderText("Press Releases"));
		System.out.println(getFooterHeaderText("Our Partners"));
		System.out.println(getFooterHeaderText("Executive Profile"));
		System.out.println(getFooterHeaderText("Privacy Shield"));
		System.out.println(getFooterHeaderText("USA (HQ) +1-914-458-4254"));

	}

	public static String getFooterHeaderText(String footerText) {

		String footerHeaderText = driver
				.findElement(By.xpath(
						"(//a[contains(text(),'" + footerText + "')])[last()]/ancestor::div[@class='footer-main']/h5"))
				.getText();

		return footerHeaderText;

	}

}
