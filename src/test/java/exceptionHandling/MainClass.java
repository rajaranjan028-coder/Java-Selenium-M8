package exceptionHandling;

public class MainClass {

	public static void main(String[] args) {
	  
		System.out.println("First line of code ");
		int a=1;
		int b=0;
	    
		//Object obj=null;
		try {
			int c=a/b;
			System.out.println(c);
		    
		   //String str=obj.toString();
			//System.out.println(str);
		
		} catch(ArithmeticException e) {
			System.out.println("Handled.............");
		} catch (NullPointerException e) {
			System.out.println("Manged...........");
		}
	    
		System.out.println("Last line of code ");
	
	}
}
