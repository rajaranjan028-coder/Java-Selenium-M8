package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumWorkOnMyFrom {
   
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/rajar/eclipse-workspace/Java-Selenium-M8/src/test/java/html/myform.html");
	    
		WebElement fname=driver.findElement(By.xpath("(//input[@type='text'])[1]"));
	               
	    fname.sendKeys("Raja");
	    
	    driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("Ranjan");
	    driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("7903225209");
	    driver.findElement(By.xpath("//input[4]")).sendKeys("rajaranjan028@gmail.com");
	    driver.findElement(By.xpath("//input[5]")).click();
	    driver.findElement(By.xpath("//input[8]")).sendKeys("Mr. Umesh Kumar Jaiswal");
	    driver.findElement(By.xpath("//input[9]")).sendKeys("Mrs. Sudha Jaiswal");
	    driver.findElement(By.xpath("//input[10]")).sendKeys("06-06-1996");
	    driver.findElement(By.id("address")).sendKeys("A.G Colony jai prakash nagar patna 800025"
	    		                                              );
	    
	    
	    Thread.sleep(5000);
	    driver.quit();
	}
}
