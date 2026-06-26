package type_casting;

class Browser{
	
	void launch() {
		System.out.println("Launching generic browser");
	}
	
}

class ChromBrowser extends Browser{
	
	void launch() {
		
		System.out.println("Launching google chrome");
	}
}

class FirefoxBrowser extends Browser{
	
	void launch(){
		System.out.println("Launching Mozilla firefox");
	}
}


public class MainClassBrowser {

	  public static void main(String[] args) {
		
		  Browser  b= new ChromBrowser();
		  b.launch();
	      b= new FirefoxBrowser();
	      b.launch();
	  
	  }
	  
	  
}
