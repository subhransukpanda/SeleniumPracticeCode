package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowDOMHandle {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://selectorshub.com/iframe-in-shadow-dom/");
		Thread.sleep(5000);
		
//		String script = "return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#app2\").shadowRoot.querySelector(\"#pizza\")";
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
//		WebElement pizza_ele = (WebElement)js.executeScript(script);
//		pizza_ele.sendKeys("Veg pizza");
		WebElement frame_ele = (WebElement)js.executeScript("return document.querySelector(\"#userName\").shadowRoot.querySelector(\"#pact1\")");
		driver.switchTo().frame(frame_ele);
		driver.findElement(By.id("glaf")).sendKeys("destiniy");
		
	}

}
