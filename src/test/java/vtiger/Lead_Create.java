package vtiger;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Lead_Create {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888");
		WebElement organization_module=driver.findElement(By.linkText("Organizations"));
		organization_module.click();
		
		Dimension d=driver.manage().window().getSize();
		System.out.println(d);
	
	    driver.quit();
	}
}
