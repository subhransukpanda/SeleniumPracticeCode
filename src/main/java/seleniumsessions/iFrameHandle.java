package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class iFrameHandle {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.formsite.com/templates/registration-form-templates/vehicle-registration-form/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//img[@title='Vehicle-Registration-Forms-and-Examples']")).click();
		Thread.sleep(2000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@id,'frame-one')]")));
		
		//prposal title
		driver.findElement(By.id("RESULT_TextField-1")).sendKeys("abc");
		
		//get todays date
		String todaysDate = driver.findElement(By.id("RESULT_TextField-2")).getAttribute("value");
		System.out.println(todaysDate);
		
		//location
		driver.findElement(By.id("RESULT_TextField-3")).sendKeys("def");
		
		//propsed date
		driver.findElement(By.id("RESULT_TextField-4")).sendKeys("2023-06-02");
		
		//description
		driver.findElement(By.id("RESULT_TextArea-5")).sendKeys("xyz");
		
		//choose file
		driver.findElement(By.id("RESULT_FileUpload-6")).sendKeys("C:\\Users\\subhransu\\Desktop\\sample.txt");
		Thread.sleep(2000);
		//firstname
		driver.findElement(By.id("RESULT_TextField-8")).sendKeys("Test");
		//lastname
		driver.findElement(By.id("RESULT_TextField-9")).sendKeys("Testing");
		//street addrse
		driver.findElement(By.id("RESULT_TextField-10")).sendKeys("pqrs");
		//addrss2
		driver.findElement(By.id("RESULT_TextField-11")).sendKeys("lmn");
		//city
		driver.findElement(By.id("RESULT_TextField-12")).sendKeys("wsdf");
		Thread.sleep(2000);
		
		//select state		
		Select select = new Select(driver.findElement(By.id("RESULT_RadioButton-13")));
		select.selectByVisibleText("Massachusetts");
		
		//get page header info(page element)
		driver.switchTo().defaultContent();
		String info = driver.findElement(By.id("tooltip")).getText();
		System.out.println(info);
		
		
	}

}
