package dropdown_practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;


public class DropdownList {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://automationwithpiyush.vercel.app/dropdown.html");
		WebElement  priCheck=driver.findElement(By.id("single-select"));
		
		Select sel1=new Select(priCheck);
		
		sel1.selectByVisibleText("London, UK");
		
		WebElement mutiDose=driver.findElement(By.id("multi-select"));
		
		Select sel2=new Select(mutiDose);
		
		if(sel2.isMultiple())
			System.out.println("Sel2 is Multiple Select Dropdown");
		else
			System.out.println("Sel2 Not Multiple Select DropDown");
		
		if(sel1.isMultiple())
			System.out.println("Sel1 is Multiple Select Dropdown");
		else
			System.out.println("Sel1 Not Multiple Select DropDown");
		System.out.println("==========================================================");
		List<WebElement> mutiDoseList=sel2.getOptions();
		
		for (WebElement i : mutiDoseList) {
			
			  System.out.println(i.getText());
		}
		
		for (WebElement y : mutiDoseList) {
			
			String t=y.getText();
		
			if(t.equals("Selenium WebDriver") || t.equals("Playwright Automation") || 
		           t.equals("Jenkins CI/CD")	 || t.equals("Docker Container")) 
			 
			y.click();
		
		}
		System.out.println("========All Selected Option In Dropdown 2=========================");
		  List<WebElement> selOptDD2=sel2.getAllSelectedOptions();
		  
		  for (WebElement i : selOptDD2) {
			 
			  System.out.println(i.getText());
		}
		  System.out.println("=================================================");
		  List<WebElement> selected1=sel2.getAllSelectedOptions();
		  
		  for (WebElement i : selected1) {
			
			  System.out.println(i.getText());
		}
		
		  
		sel2.deselectAll();
		sel2.selectByIndex(2);
		sel2.selectByIndex(3);
		sel2.selectByIndex(6);
		
		sel2.selectByValue("sel");
		sel2.selectByValue("pw");
		sel2.selectByValue("app");
		sel2.selectByValue("jen");
		
		System.out.println("=================================================");
		  List<WebElement> selected2=sel2.getAllSelectedOptions();
		  
		  for (WebElement i : selected2) {
			
			  System.out.println(i.getText());
		}
		
		
	    	  
		  
		  
		  
		  
		Thread.sleep(4000);
		driver.quit();
		
	}
}
