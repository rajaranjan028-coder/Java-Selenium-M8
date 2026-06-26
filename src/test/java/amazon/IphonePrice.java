package amazon;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IphonePrice {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.amazon.in/");
		WebElement searchBar=driver.findElement(By.id("twotabsearchtextbox"));
		searchBar.sendKeys("iPhone");
		WebElement searchIcon=driver.findElement(By.id("nav-search-submit-text"));
		searchIcon.click();
		
		List<WebElement> products = driver.findElements(
			    By.xpath("//div[@data-component-type='s-search-result']")
			);

			for (WebElement product : products) {

			    try {
			        String name = product.findElement(
			            By.xpath(".//span[contains(.,'iPhone')]")
			        ).getText();

			        String price = product.findElement(
			            By.xpath(".//span[@class='a-price-whole']")
			        ).getText();

			        System.out.println(name + " ---> " + price);
			    } catch (Exception e) {
			        // skip non-iPhone items
			    }
			}
		
		Thread.sleep(4000);
		driver.quit();
		
		
	}
}
