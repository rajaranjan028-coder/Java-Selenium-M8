package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Practice_On_PiyushSir_WebElementPage {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.silentOutput", "true");
		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://automationwithpiyush.vercel.app/elements.html");
		
		WebElement //fullname=driver.findElement(By.id("name"));
                   //fullname=driver.findElement(By.cssSelector("#name"));
                   //fullname=driver.findElement(By.cssSelector("input[placeholder='John Doe']"));
                   //fullname=driver.findElement(By.xpath("//input[@id='name']"));
                   fullname=driver.findElement(By.xpath("//input[contains(@placeholder,'John')]"));
                   
                   fullname.sendKeys("John Deo");
                   
        WebElement //emailAddress=driver.findElement(By.id("email"));
                   //emailAddress=driver.findElement(By.cssSelector("#email"));
                   //emailAddress=driver.findElement(By.cssSelector("input[placeholder='john@example.com']"));
                   //emailAddress=driver.findElement(By.xpath("//input[@id='email']"));
                   emailAddress=driver.findElement(By.xpath("//input[contains(@id,'email')]"));
        
                    emailAddress.sendKeys("john@exmaple.com");
                    
        WebElement  //shippingAddress=driver.findElement(By.id("address"));
                    //shippingAddress=driver.findElement(By.tagName("textarea"));
                    //shippingAddress=driver.findElement(By.cssSelector("#address"));
                    //shippingAddress=driver.findElement(By.xpath("//textarea[@rows='2']"));
                    //shippingAddress=driver.findElement(By.xpath("//textarea[contains(@placeholder,'Park')]"));
                    shippingAddress=driver.findElement(By.xpath("//textarea[@rows='2'and @id='address']"));
                    
                    shippingAddress.sendKeys("123 Apple Park Way...");
                   
       WebElement maleButton=driver.findElement(By.cssSelector("input[value='male']")); 
                  
       
                  maleButton.click();
                    
       WebElement femaleButton=driver.findElement(By.xpath("//input[@value='female']"));             
        	
	
	              femaleButton.click();
	              
	   WebElement //availabelDaysS=driver.findElement(By.id("sunday"));
	              availabelDaysS=driver.findElement(By.cssSelector("#sunday"));
	              
	              availabelDaysS.click();
	              
	   WebElement availabelDaysM=driver.findElement(By.id("monday"));
	              
	              availabelDaysM.click();
	              
	   WebElement availabelDaysT=driver.findElement(By.id("tuesday"));
	   
	              availabelDaysT.click();
	              
	   WebElement availabelDaysW=driver.findElement(By.id("wednesday"));
	   
	              availabelDaysW.click();
	              
	     driver.findElement(By.id("country")).click();
	              
	   WebElement regionUs=driver.findElement(By.cssSelector("option[value='usa']")); 
	   
	              regionUs.click();
	              
	     driver.findElement(By.id("country")).click();        
	 
	   WebElement //regionsUk=driver.findElement(By.xpath("//option[text()='United Kingdom']"));
	              regionsUk=driver.findElement(By.xpath("//option[@value='uk']"));
	             regionsUk.click();
	             
	    driver.findElement(By.id("country")).click();
	    
	    WebElement regionsCa=driver.findElement(By.xpath("//option[text()='Canada']"));
	    
	               regionsCa.click();
	            
	        
	     driver.findElement(By.id("country")).click();
	       	    
	   WebElement regionsIn=driver.findElement(By.xpath("//option[text()='India']"));
	       	    
	       	      regionsIn.click();
	       	      
	       	   driver.findElement(By.id("country")).click();
	   	    
	   WebElement regionsChi=driver.findElement(By.xpath("//option[text()='China']"));
	   	    
	   	               regionsChi.click();    	      
	
	   	               
	   	           
	   	 	    
	  WebElement //appointmentDate=driver.findElement(By.id("datepicker"));
                 //appointmentDate=driver.findElement(By.cssSelector("#datepicker"));	   	 	    
	   	 	     appointmentDate=//driver.findElement(By.cssSelector("input[type='date']"));          
                                driver.findElement(By.xpath("//input[@type='date']"));
                 appointmentDate.sendKeys("09-09-1900");
                 
      WebElement noticeAlert=driver.findElement(By.cssSelector("button[onclick='triggerAlert()']"));
                 noticeAlert.click();
                 //driver.findElement(By.id("modal-btn-confirm")).click();
	   	           driver.findElement(By.xpath("//button[text()='OK']")).click();    
	   	         // driver.findElement(By.cssSelector("button[ondblclick='copyText()']")).click();
	   	           Thread.sleep(4000);
	   WebElement confirmAction=driver.findElement(By.cssSelector("button[onclick='triggerConfirm()']"));	           
	   	          confirmAction.click();
	   	          
	   	          driver.findElement(By.xpath("//button[text()='Yes, Proceed']")).click();
    	   	      Thread.sleep(4000);    
	   	          confirmAction.click();
	   	          driver.findElement(By.xpath("//button[text()='Cancel']")).click();
	   	          Thread.sleep(4000);
	   WebElement inputPrompt=driver.findElement(By.xpath("//button[@onclick='triggerPrompt()']"));	          
	   	          inputPrompt.click();
	   	          
	   	          driver.findElement(By.cssSelector("#modal-input")).clear();
	   	          driver.findElement(By.cssSelector("#modal-input")).sendKeys("Raja Ranjan");
	   	          Thread.sleep(4000);
	   	 WebElement saveButton =driver.findElement(By.xpath("//button[text()='Save']"));
	   	            saveButton.click();
	   	            Thread.sleep(4000);
	   	            
	   	            inputPrompt.click();
	   	            driver.findElement(By.xpath("//button[text()='Cancel']")).click();
	   	            
	   	 /*WebElement newTab=driver.findElement(By.xpath("//button[@onclick='openNewWindow()']"));           
	   	            newTab.click();
	   	            Thread.sleep(4000);
	   	  */          
	   	            
	   	
	   	 WebElement helloWorld=driver.findElement(By.id("field1"));
	   	           helloWorld.click();
	   	           
	   	 WebElement copyDestination=driver.findElement(By.id("field2"));
	   	            copyDestination.click();
	   	            
	   	 WebElement doubleClick1=driver.findElement(By.xpath("//button[@ondblclick='copyText()']"));           
	   	            
	   	   Actions dClick=new Actions(driver);
	   	            
                  
	   	            dClick.doubleClick(doubleClick1).perform();
	   	           
	   Thread.sleep(4000);
	   driver.quit();
	
	}
}
