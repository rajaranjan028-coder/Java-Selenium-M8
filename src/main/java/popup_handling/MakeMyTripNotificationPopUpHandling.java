package popup_handling;

import java.time.Duration;

//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MakeMyTripNotificationPopUpHandling {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeOptions setting=new ChromeOptions();
		setting.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(setting);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.makemytrip.com//");
		
		//JavascriptExecutor je=(JavascriptExecutor) driver;
		
		//je.executeScript("window.location='https://www.yatra.com/'");
		
		
		Thread.sleep(4000);
		//driver.quit();
		
	}
}
