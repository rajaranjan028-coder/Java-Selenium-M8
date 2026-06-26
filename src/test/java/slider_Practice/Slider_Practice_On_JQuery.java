package slider_Practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider_Practice_On_JQuery {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://jqueryui.com/slider/");
		
		driver.switchTo().frame(0);
		WebElement slider=driver.findElement(By.id("slider"));
		
		Actions  act=new Actions(driver);
		
		act.moveToElement(slider).moveByOffset(300, 0).click().pause(Duration.ofSeconds(2))
		.moveByOffset(-300, 0).click().build().perform();
		
		driver.switchTo().defaultContent();
		
		//driver.get("https://www.facebook.com/");
		
		driver.findElement(By.linkText("Colorpicker")).click();
		
		driver.switchTo().frame(0);
		
		WebElement sli=driver.findElement(By.id("red"));
		
		act.moveToElement(sli).moveByOffset(-50, 0).click().pause(Duration.ofSeconds(2))
		.moveByOffset(150, 0).click().build().perform();
		
		act.dragAndDropBy(sli, 200, 0).release().build().perform();
		
		driver.switchTo().defaultContent();
		
		WebElement pic=driver.findElement(By.xpath("//strong[text()='jQuery UI in Action']"));
		
		act.scrollToElement(pic).build().perform();
		WebElement tex=driver.findElement(By.partialLinkText("Powered"));
		act.scrollToElement(tex).build().perform();
		WebElement ppp=driver.findElement(By.linkText("jQuery"));
		act.scrollToElement(ppp).build().perform();
		act.click(ppp).build().perform();
		
		WebElement baa=driver.findElement(By.linkText("Learn more"));
		act.scrollToElement(baa).build().perform();
		
		Thread.sleep(4000);
		driver.quit();
	}
}
