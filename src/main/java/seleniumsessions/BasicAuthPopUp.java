package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicAuthPopUp {

	public static void main(String[] args) {
		
		String userName = "admin";
		String password = "admin";
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://"+userName+":"+password+"@"+"the-internet.herokuapp.com/basic_auth");

	}

}
