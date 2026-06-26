package html;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeWebElementMethodOnPiyushSirWebApp {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://automationwithpiyush.vercel.app/elements.html");
		
		List<WebElement> allInput= driver.findElements(By.tagName("input"));
		
		for(WebElement x: allInput) {
			
			System.out.println(x);
		}
	
	     System.out.println("==================================================================================================");
	     
	     System.out.println("Total Input Tag in Web Page = "+allInput.size());
	   
	     for(WebElement y:allInput) {
	    	 
	    	 String value=y.getAttribute("id");
	    	 String value1=y.getAttribute("value");
	    	 
	    	 if(value!=null && value.equals("name")) {
	    		 	y.sendKeys("John Doe");
	    		 	
	    		 	if(y.isDisplayed()) {
	    		 		System.out.println("Writen the text on Full Name text field successfully ");
	    		 	}
	    	 }
	    			 
	    	 else if(value!=null && value.equals("email")) {
	    		 
	    		  y.sendKeys("john@exmple.com");
	    		  
	    		  if(y.isDisplayed()) {
	    			  
	    			  System.out.println("Writen the the text on Email Address text feild Successfully");
	    		  }
	    	 }
	    	 
	    	 else if(value!=null && value.equalsIgnoreCase("Sunday")) {
	    		 
	    		 y.click();
	    		 
	    		 if(y.isEnabled()) {
	    			 
	    			  System.out.println("Successfully clicked on sunday checkbox");
 
	    		 }
	    	 }
	     
               else if(value!=null && value.equalsIgnoreCase("Monday")) {
	    		 
	    		 y.click();
	    		 
	    		 if(y.isEnabled()) {
	    			 
	    			  System.out.println("Successfully clicked on Monday checkbox");
 
	    		 }
	    	 }
	     
               else if(value!=null && value.equalsIgnoreCase("tuesday")) {
  	    		 
  	    		 y.click();
  	    		 
  	    		 if(y.isEnabled()) {
  	    			 
  	    			  System.out.println("Successfully clicked on tuesday checkbox");
   
  	    		 }
  	    	 }
	     
               else if(value!=null && value.equalsIgnoreCase("Wednesday")) {
  	    		 
  	    		 y.click();
  	    		 
  	    		 if(y.isEnabled()) {
  	    			 
  	    			  System.out.println("Successfully clicked on Wednesday checkbox");
   
  	    		 }
  	    	 }
	     
               else if(value!=null && value.equalsIgnoreCase("datepicker")) {
  	    		 
  	    		 y.sendKeys("09-09-1900");
  	    		 
  	    		 if(y.isDisplayed()) {
  	    			 
  	    			  System.out.println("Successfully Enter a date");
   
  	    		 }
  	    	 } 
	    	  
               else if(value!=null && value.equalsIgnoreCase("field1")) {
    	    		 
    	    		 y.click();
    	    		 
    	    		 if(y.isEnabled()) {
    	    			 
    	    			  System.out.println("Successfully click Hellow world ");
     
    	    		 }
    	    	 } 
               else if(value!=null && value.equalsIgnoreCase("field2")) {
  	    		 
  	    		 y.click();
  	    		 
  	    		 if(y.isEnabled()) {
  	    			 
  	    			  System.out.println("Successfully click Hellow world Bold letter");
   
  	    		 }
  	    	 } 	     
	     
               else if(value1!=null && value1.equalsIgnoreCase("male")) {
    	    		 
    	    		 y.click();
    	    		  Thread.sleep(5000);
    	    		 if(y.isSelected()) {
    	    			 
    	    			  System.out.println("Successfully click male radio button letter");
    	    		 }
               }		 
	     
               else if(value1!=null && value1.equals("female")) {
  	    		 
  	    		 y.click();
  	    		 if(y.isSelected()) {
	    			 
	    			  System.out.println("Successfully click female radio button letter");
	    		 } 
  	    		

             }		 
	     
	     }
	 
	
	    Thread.sleep(4000);
	    driver.quit();
	    
	}

}
