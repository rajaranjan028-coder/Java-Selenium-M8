package html;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Practice_Potal_ByPushSir {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://automationwithpiyush.vercel.app/locators.html");
		
		driver.findElement(By.id("login-username")).sendKeys("Raja Ranjan");
		
		driver.findElement(By.linkText("Go to Dashboard")).click();
		
		driver.findElement(By.partialLinkText("Click here to read")).click();
		
		driver.findElement(By.name("user_email_address")).sendKeys("rajaranjan028@gmail.com");
		
		List<WebElement> byClassName=driver.findElements(By.className("avatar-image"));
		
		for(WebElement x: byClassName) {
			
			System.out.println(x);
		}
		
		System.out.println("===============================================================================================");
		
		List<WebElement>  byTagName=driver.findElements(By.tagName("a"));
		
		for(WebElement y: byTagName) {
			
			System.out.println(y);
		}
		
		
	    driver.findElement(By.cssSelector("input[type='password']")).sendKeys("123@123@1Raja");
		Thread.sleep(2000);
	    driver.findElement(By.cssSelector("div.items-center>span.css-child")).click();
	    
	    driver.findElement(By.xpath("//input[@type='text' and @placeholder='Search Products...']")).sendKeys("Apple macbook");
		
	    driver.findElement(By.xpath("//button[contains(text(),'Confirm')]")).click();
	    
	    Map<String,String> xpathEle=new LinkedHashMap<>();
	    
	    xpathEle.put("start-with() practice", "//div[starts-with(@id,'success')]");
	    xpathEle.put("contains() practice", "//div[contains(text(),'con')]");
	    xpathEle.put("Ends-with (use CSS $= or complex XPath)", "//div[contains(text(),'Ends-with (use CSS $= or complex XPath)')]");
	    		
	    System.out.println("==============================================================================================================");
	    
	    xpathEle.forEach((key,value)->{ 
	    	System.out.println(key+"  :  "+value);
	    });
	    
	    driver.findElement(By.xpath("//input[@value='Update Profile' and @type='submit']")).click();
	    
	    driver.findElement(By.xpath("//td[text()='Developer']/..//button")).click();
	    driver.findElement(By.xpath("//td[text()='Jane Smith']/..//button")).click();
	   // driver.findElement(By.xpath("//td[text()='Analyst']/following-sibling::td/button")).click();
	    driver.findElement(By.xpath("//td[text()='Analyst']/..//button")).click();
	    
	    driver.findElement(By.xpath("//p[text()='Axes Practice (Parent/Child/Ancestor):']/..//span")).click();
	    driver.findElement(By.xpath("//div/label[1]/input")).click();
	    driver.findElement(By.xpath("//div/label[2]/input")).click();
	    driver.findElement(By.xpath("//div/label[3]/input")).click();
	    
	    
	    Thread.sleep(4000);
		driver.quit();
		
		
	}
}
