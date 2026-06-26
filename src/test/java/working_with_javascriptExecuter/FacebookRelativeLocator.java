package working_with_javascriptExecuter;

import java.time.Duration;

import static org.openqa.selenium.support.locators.RelativeLocator.with;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class FacebookRelativeLocator {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	    driver.get("https://www.facebook.com/");
	    
	    WebElement pass=driver.findElement(By.name("pass"));
	    
	    WebElement log=driver.findElement(with(By.tagName("input")).above(pass));
	    WebElement logB=driver.findElement(with(By.tagName("span")).below(pass));
	    log.sendKeys("Raja Ranjan");
	    pass.sendKeys("123456");
	    Thread.sleep(4000);
	    logB.click();
	
	}
}
