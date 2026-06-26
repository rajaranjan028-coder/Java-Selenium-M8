package type_casting;

class TestRunner{
	
	void executeTest() {
		System.out.println("Executing a generic test....");
	}
}

class Smoketest extends TestRunner{
	
	void executeTest() {
		System.out.println("Executing quick smoke Test");
	}
	
}
class RegressionTest extends TestRunner{
	
	void executeTest() {
		System.out.println("Executing deep regression test");
	}
	
}

public class MainClassTestRunner {

	 public static void main(String[] args) {
		
		 TestRunner myTest= new Smoketest();
		 myTest.executeTest();
		 myTest= new RegressionTest();
		 myTest.executeTest();
	}
}
