package seleniumsessions2025;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableQuestion {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/html/html_tables.asp");
		List<WebElement> eleList = driver.findElements(By.cssSelector("table#customers td"));
//		System.out.println(eleList.size());
//		for(WebElement e : eleList) {
//			String text = e.getText();
//			System.out.println(text);
//			if(text.equals("Italy")) {
//				System.out.println("Italy pass");
//				break;
//			}
//		}
		System.out.println("-----------");
		ArrayList<String> tableText = new ArrayList<>();
		for(WebElement e : eleList) {
			String text = e.getText();
			tableText.add(text);
		}
		System.out.println(tableText);
		System.out.println("Total No of values = "+tableText.size());
		List<WebElement> rows = driver.findElements(By.cssSelector("table#customers tr"));
		int actRowCount = rows.size()-1;
		System.out.println("Row Count= "+actRowCount);
		List<WebElement> colums = driver.findElements(By.cssSelector("table#customers th"));
		int actColCount = colums.size();
		System.out.println("Col count= "+actColCount);
		for(int i=1,j=1; i<=actRowCount; i++,j++) {
			for(int n=0; n<tableText.size();n++) {
				
			}
			
		}
		
		
		
		
		
		
		
	}

}
