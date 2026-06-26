package working_with_javascriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassPractice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/js-executor.html");
		WebElement hiddenT=driver.findElement(By.id("hidden-treatment-input"));
		WebElement dReports=driver.findElement(By.className("fa-download"));
		Duration d=driver.manage().timeouts().getImplicitWaitTimeout();
		System.out.println(d);
	    JavascriptExecutor js= (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].value='Raja Ranjan';",hiddenT);
		js.executeScript("window.scrollBy(0,500);");
		js.executeScript("arguments[0].click();",dReports);
	
		//driver.manage().timeouts().
		
	    Thread.sleep(4000);
		driver.quit();
	}
}
