package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumWorkOnSirWeb {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://automationwithpiyush.vercel.app/locators.html");
		
		driver.findElement(By.id("email")).sendKeys("Raja Ranjan");
		driver.findElement(By.name("pass")).sendKeys("!23Raja333");
		driver.findElement(By.className("custom-checkbox")).click();
		//driver.findElement(By.cssSelector("button[type='submit']")).click();
		driver.findElement(By.partialLinkText("Register")).click();
	   
		//For First name to locate by different locators
		// driver.findElement(By.name("firstname")).sendKeys("Raja");
		//driver.findElement(By.cssSelector("input[placeholder='First name']")).sendKeys("Raja");
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Raja");
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("Ranjan");
		driver.findElement(By.cssSelector("#day")).sendKeys("6");
		driver.findElement(By.xpath("//select[contains(@name,'birthday_month')]")).sendKeys("Jun");
		driver.findElement(By.cssSelector("#year")).sendKeys("1996");
		
		
		
	
		
		
		
		Thread.sleep(4000);
		driver.quit();
	}
}
