package working_with_sync;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Sync_WebPageOfPiyushSir {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/synchronization.html");
		
		WebElement startProcess=driver.findElement(By.xpath("//button[contains(text(),'START PROCESS')]"));
	    
		startProcess.click();
		
		WebElement stopProcess=driver.findElement(By.xpath("//button[contains(text(),'STOP')]"));
		stopProcess.click();
		
		Thread.sleep(10000);
		driver.quit();
		
	
	}
}
