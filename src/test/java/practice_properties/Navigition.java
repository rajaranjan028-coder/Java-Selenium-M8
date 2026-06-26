package practice_properties;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Navigition {

	
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws MalformedURLException {
		
		ChromeOptions setting=new  ChromeOptions();
		setting.setPageLoadStrategy(PageLoadStrategy.EAGER);
		
		WebDriver driver=new ChromeDriver(setting);
		
		driver.manage().window().maximize();
		driver.navigate().to("https://www.facebook.com");
	
		URL url=new URL("https://www.google.com");
	    driver.navigate().to(url);
	    driver.navigate().back();
	    driver.navigate().forward();
	    driver.navigate().refresh();
	}
}
