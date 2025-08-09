package seleniumsessions2025;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowPopupConcept {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 String parentWindowId = driver.getWindowHandle();
		 Thread.sleep(3000);
		 
		 driver.switchTo().newWindow(WindowType.TAB);
		 driver.get("https://www.google.com");
		 System.out.println(driver.getTitle());
		 driver.close();
		 driver.switchTo().window(parentWindowId);
		 System.out.println(driver.getTitle());
//		 WebElement lindedin_ele = driver.findElement(By.cssSelector("a[href*='linkedin']"));
//		 WebElement facebook_ele = driver.findElement(By.cssSelector("a[href*='facebook']"));
//		 WebElement twitter_ele = driver.findElement(By.cssSelector("a[href*='twitter']"));
//		 WebElement youtube_ele = driver.findElement(By.cssSelector("a[href*='youtube']"));
		 
//		 Set<String> handles = driver.getWindowHandles();
//		 Iterator<String> it = handles.iterator();
//		 String parentId = it.next();
//		 System.out.println("parent winddowid = "+parentId);
//		 String childId = it.next();
//		 System.out.println("child windowId = "+childId);
//		 driver.switchTo().window(childId);
//		 System.out.println(driver.getCurrentUrl());
//		 driver.close();
//		 driver.switchTo().window(parentId);
//		 System.out.println(driver.getCurrentUrl());
		 
//		 lindedin_ele.click();
//		 facebook_ele.click();
//		 twitter_ele.click();
//		 youtube_ele.click();
//		 
//		 Set<String> handles = driver.getWindowHandles();
//		 Iterator<String> it = handles.iterator();
//		 while(it.hasNext()) {
//			 String childWindowId = it.next();
//			 driver.switchTo().window(childWindowId);
//			 System.out.println(driver.getCurrentUrl());
//			 if(!childWindowId.equals(parentWindowId)) {
//				 driver.close();
//			 }
//		 }
//		 driver.quit();
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
	}

}
