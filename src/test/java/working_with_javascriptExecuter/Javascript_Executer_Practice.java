package working_with_javascriptExecuter;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascript_Executer_Practice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor jsE= (JavascriptExecutor)driver;
		jsE.executeScript("window.location='https://www.icc.com';");
		jsE.executeScript("window.scrollTo(0,1000);");
	    Thread.sleep(2000);
	    
		jsE.executeScript("window.location='https://www.redbus.com';");
		jsE.executeScript("window.scrollTo(0,1000);");
		Thread.sleep(4000);

		jsE.executeScript("window.scrollBy(0,1000)");
		
		
		Thread.sleep(4000);
		driver.quit();
		
	}
}
