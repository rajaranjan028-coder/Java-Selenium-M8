package to_do_work;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	    driver.get("http://www.facebook.com");
	    
	    Duration d=driver.manage().timeouts().getPageLoadTimeout();
	    Duration d2=driver.manage().timeouts().getImplicitWaitTimeout();
	    System.out.println(d+" "+d2);
		
	}
}
