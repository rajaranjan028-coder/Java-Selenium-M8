package takesscreenshort_of_facebook;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;


public class Facebook_Screenshort {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.facebook.com");
		
		Thread.sleep(2000);
		
		TakesScreenshot tks= (TakesScreenshot) driver;  
	
	    File scr= tks.getScreenshotAs(OutputType.FILE);
	    
	    File des=new File("./error_screenshort/fBook.png");
	    
	    FileHandler.copy(scr, des);
	    
	    WebElement login=driver.findElement(By.xpath("//span[text()='Log in']"));
	    File scr1=login.getScreenshotAs(OutputType.FILE);
	    File des1=new File("./error_screenshort/facebookLoginButton.png");
        FileHandler.copy(scr1,des1);
        
        
	    Thread.sleep(4000);
	    driver.quit();
	    
	}
}
