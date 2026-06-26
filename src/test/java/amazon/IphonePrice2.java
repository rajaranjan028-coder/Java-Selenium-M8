package amazon;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IphonePrice2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.amazon.in/");
		WebElement searchBar=driver.findElement(By.id("twotabsearchtextbox"));
		searchBar.sendKeys("iPhone");
		WebElement searchIcon=driver.findElement(By.id("nav-search-submit-text"));
		searchIcon.click();
		
		List<WebElement> price=driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		List<String> groupPrice=new ArrayList<>();
		for(WebElement i:price) {
			
			String pp=i.getText();
			groupPrice.add(pp);
		}
		
		
		for(String i: groupPrice) {
			
			System.out.println(i);
		}
		
		Thread.sleep(4000);
		driver.quit();
		
		
	}
}
