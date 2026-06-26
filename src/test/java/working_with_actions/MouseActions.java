package working_with_actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class MouseActions {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://automationwithpiyush.vercel.app/actions.html");

		WebElement src = driver.findElement(By.id("prod-laptop"));
		WebElement dest = driver.findElement(By.id("cart-zone"));

//		Select sel = new Select(element);

//		Create object of Actions class
		Actions act = new Actions(driver);

		act.dragAndDrop(src, dest).build().perform();

		Thread.sleep(3000);
//		driver.quit();
	}
}
