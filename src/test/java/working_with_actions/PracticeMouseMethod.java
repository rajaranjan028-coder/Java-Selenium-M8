package working_with_actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PracticeMouseMethod {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/actions.html");
		
		Actions act=new Actions(driver);
		
		WebElement hoverMe=driver.findElement(By.xpath("//button[contains(text(),'Hover')]"));
		act.moveToElement(hoverMe).build().perform();
		
		WebElement clickIcon=driver.findElement(By.id("click-icon"));
		act.click(clickIcon).build().perform();
		
		WebElement rightClickArea=driver.findElement(By.id("right-click-area"));
		act.contextClick(rightClickArea).build().perform();
		
		WebElement  chargeIcon=driver.findElement(By.id("db-icon"));
		act.doubleClick(chargeIcon).build().perform();
		
		WebElement figureIcon=driver.findElement(By.id("hold-icon"));
		act.clickAndHold(figureIcon).build().perform();
		Thread.sleep(3000);
		act.release().build().perform();
		
		List<WebElement> pro=new ArrayList<>();
		WebElement destLoc=driver.findElement(By.id("cart-placeholder"));
		WebElement lapPro=driver.findElement(By.id("prod-laptop"));
		WebElement iphonPro=driver.findElement(By.id("prod-phone"));
		WebElement watchPro=driver.findElement(By.id("prod-watch"));
		WebElement headsetPro=driver.findElement(By.id("prod-headphones"));
		
	    pro.add(headsetPro);
	    pro.add(watchPro);
	    pro.add(iphonPro);
	    pro.add(lapPro);

	    
	    for(WebElement x: pro) {
	    	
	    	    act.dragAndDrop(x, destLoc).build().perform();
	        Thread.sleep(500);
	    }
	    
	   
            
		Thread.sleep(5000);
		driver.quit();
		
	}
	
}
