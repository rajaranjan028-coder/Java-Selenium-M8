package working_with_sync;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Implement_Imp_wait {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/synchronization.html");
		
		Thread.sleep(2000);
	
		WebElement startProcess = driver.findElement(By.xpath("//button[contains(text(), 'START')]"));
		startProcess.click();
		
		WebElement stopProcess = driver.findElement(By.xpath("//button[contains(text(), 'STOP')]"));
		stopProcess.click();

		driver.findElement(By.id("trigger-input")).click();
		
		driver.findElement(By.id("target-input")).sendKeys("qwerty");
		
    
		driver.quit();
	}
}
