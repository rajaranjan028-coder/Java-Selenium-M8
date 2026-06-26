package selenium;

interface SearchContext{
	
	   void findElement();
	   void findElements();
}

interface TakesScreenshort{
	
	    void getScreenshortAs();
}

interface WebDriver extends SearchContext{
	
	    void get();
	    void close();
}

interface JavaScriptExecuter{
	
	     void executeScript();
	     void executeAsyncScript();
}

abstract class RemoteWebDriver implements TakesScreenshort,WebDriver,JavaScriptExecuter{
	   
}

class ChromeDriver extends RemoteWebDriver{
	
	public void findElement() {
		
		System.out.println("This is Find Element Methods");
	}
    
	public void findElements() {
		
		System.out.println("This is Find Elements Method");
	}
	
	public void getScreenshortAs() {
		
		System.out.println("This is get Screenshort Method");
	}
    public void get() {
    	
    	System.out.println("This is get Method");
    }
    
    public void close() {
    	
    	System.out.println("This is close Method");
    }
    
    public void executeScript() {
    	
    	System.out.println("This is execute Script Method");
    }
    public void executeAsyncScript() {
    	
    	System.out.println("This is execute Async Script Method");
    }

}


public class MainClassSel {
     
	public static void main(String[] args) {
		
	
	    ChromeDriver cd= new ChromeDriver();
	    cd.findElement();
	    cd.findElements();
	    cd.getScreenshortAs();
	    cd.get();
	    cd.close();
	    cd.executeScript();
	    cd.executeAsyncScript();
	
	}    
}
