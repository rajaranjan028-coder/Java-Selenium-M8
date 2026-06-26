package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SeleniumWorkOnFacebook {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://facebook.com/");
		
		driver.findElement(By.xpath("//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div/div[1]")).click();
	    driver.findElement(By.cssSelector("#_R_1cl2p4jikacppb6amH1_")).sendKeys("Raja");
	    driver.findElement(By.cssSelector("#_R_1kl2p4jikacppb6amH1_")).sendKeys("Ranjan");
	    Select day=new Select(driver.findElement(By.cssSelector("#_r_3_ > div")));
	    day.selectByValue("6");
	   
	    driver.findElement(By.cssSelector("#_R_6ad8p4jikacppb6amH1_")).sendKeys("7903225209");
	
	
	}
}
