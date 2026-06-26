package vtiger;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LoginPage {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("http://localhost:8888/");
		WebElement login=driver.findElement(By.name("user_name"));
		login.sendKeys("admin");
		WebElement password=driver.findElement(By.name("user_password"));
		password.sendKeys("manager");
		WebElement logbutton=driver.findElement(By.id("submitButton"));
		logbutton.click();
		
		Thread.sleep(4000);
		Actions action=new Actions(driver);
		WebElement imgadmistrator=driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		action.moveToElement(imgadmistrator).build().perform();
		WebElement signout=driver.findElement(By.linkText("Sign Out"));
		signout.click();
		
		Thread.sleep(4000);
		driver.quit();
	}
}
