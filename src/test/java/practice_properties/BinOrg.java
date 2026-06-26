package practice_properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BinOrg {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://bookmytrip.com");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.location='https://redbus.com';");
		js.executeScript("window.scrollBy(0,200)");
		
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,700)");
		
	    js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	
	    WebElement ele=driver.findElement(By.id("search_butn"));
	    
	    js.executeScript("arguments[0].scrollIntoView(true);", ele);
	}
}
