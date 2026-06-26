package abstraction;

abstract class Student{
	
	abstract void study();
}

class Selenium extends Student{
	/*
	 *  As we extend Student and Student class is abstract class So Selenium class
	 *  should be either a abstract class(For ex we have to made the class like this : abstract class Selenium extends Student) if not then Selenium class has to must give body
	 *  to abstract method study() or override it abstract method study(). 
	 */
	
	  void study() {
		  
		  System.out.println("basic and advance");
	  }
	  
	  
	  void execute() {
		  
		  System.out.println("Automation");
	  }
}


public class MainClass {

	public static void main(String[] args) {
		
	}
}
