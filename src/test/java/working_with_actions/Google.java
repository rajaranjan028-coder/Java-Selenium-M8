package working_with_actions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Google {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.google.com/");

		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("selenium");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));

		List<WebElement> suggestions = driver.findElements(By.xpath("//ul[@role='listbox']//li"));

		System.out.println("Size = " + suggestions.size());

		for (WebElement ele : suggestions) {
			String text = ele.getText().trim();

			if (!text.isEmpty()) {
				System.out.println(text);
			}
		}

		Dimension y=driver.manage().window().getSize();
		System.out.println(y);
		     int hei=    y.height;
		     System.out.println(hei);
		     int width=y.width;
		     System.out.println(width);
		     
	    Point win=driver.manage().window().getPosition();
	    System.out.println(win);
	    int x_axis=win.x;
	    System.out.println(x_axis);
	    int y_axis=win.y;
	    System.out.println(y_axis);
	    
	    driver.manage().window().setSize(new Dimension(1000,500));
	    System.out.println(driver.manage().window().getPosition());
		Thread.sleep(5000);
		driver.quit();
	
	}
}