package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import customexception.FrameworkException;

public class BrowserUtil {
	
	private WebDriver driver;
	
	public WebDriver launchBrowser(String browserName) {
		System.out.println("Browser name is : "+browserName);
			if(browserName==null) {
				System.out.println("BrowserName can not be null");
				throw new FrameworkException("BROWSERVANNOTBENULL");
			}
		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;

		default:
			System.out.println("Please pass the right browser : "+browserName);
			throw new FrameworkException("NOTVALIDBROWSER");
		}
		return driver;
	}
	
	public void enterUrl(String url) {
		if(url.contains("http")) {
			driver.get(url);
		}else {
			throw new FrameworkException("URL should have http(s)");
		}
	}
	
	public String getPageTitle() {
		return driver.getTitle();
	}
	public String getPageUrl() {
		return driver.getCurrentUrl();
	}
	public void quitBrowser() {
		driver.quit();
	}
	
	
	
	
	
	
	

}
