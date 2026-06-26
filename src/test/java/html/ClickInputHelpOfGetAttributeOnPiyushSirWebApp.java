package html;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ClickInputHelpOfGetAttributeOnPiyushSirWebApp {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://automationwithpiyush.vercel.app/elements.html");
	
/*
 Write a script to click on an input who has id sunday(must use getAttribute
 do not use findElement())
 */
		List<WebElement> inpEle=driver.findElements(By.tagName("input"));
		
		for(WebElement x:inpEle) {
			
			String sun=x.getAttribute("id");
			
			if(sun!=null && sun.equals("sunday")) {
				x.click();
			    if(x.isEnabled()) {
			    	System.out.println("Successfully Clicked");
			    }
			}
			
		}
		
		
		Thread.sleep(4000);
		driver.quit();
	}

}
