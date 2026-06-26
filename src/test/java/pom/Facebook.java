package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import generic_utility.WebDriverUtility;

public class Facebook {
        
	    public Facebook(WebDriver driver){
	    	
	    	   PageFactory.initElements(driver, this);
	    }
	 
	    @FindBy(name="email")
		private  WebElement un;
	    
	    public WebElement getUserNameField() {
	    	
	    	    return un;       
	    }
	    
	    @FindBy(name="pass")
	    private WebElement ps;
	    
	    public WebElement getPasswordField() {
	    	    return ps;
	    }
	    
	    @FindBy(xpath="//span[text()='Log in']")
	    private WebElement lB;
	    
	    public WebElement getLogInButton() {
	    	  
	    	    return lB;
	    }
	
	
	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver=new ChromeDriver();
	
	    WebDriverUtility obj=new WebDriverUtility(driver);
	    
	    String url="http://www.facebook.com/";
	    obj.openUrl(url);
	    obj.maxWindow();
	    obj.waitForPageLoad(15);
	    
	    Facebook fb=new Facebook(driver);
	    	
	    WebElement ub=fb.getUserNameField();
	    WebElement ps=fb.getPasswordField();
	    WebElement lB=fb.getLogInButton();
//	    driver.navigate().refresh();
	    ub.sendKeys("7903225209");
//	    driver.navigate().refresh();
	    ps.sendKeys("1234567");
	    driver.navigate().refresh();
	    Thread.sleep(2000);
	    lB.click();
	    
	    	 
	    Thread.sleep(5000);
	    driver.quit();
	}
}
