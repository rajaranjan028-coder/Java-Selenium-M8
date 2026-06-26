package type_casting;

class TestCase{
	
	String testName;
	String expectedUrl;
	
	TestCase(String testName, String expectedUrl){
		
		this.testName=testName;
		this.expectedUrl=expectedUrl;
		
	}
    public boolean verifyUrl(String actualUrl) {
    	if(actualUrl.equals(this.expectedUrl)) {
    		return true;
    	}
      return false;
    }
 
}



public class MainTestCase {
 
	public static void main(String[] args) {
		TestCase tc= new TestCase("Vibium Login Test","vibium.com/login");
		System.out.println(tc.verifyUrl("vibium.com/login"));
		
	}
}
