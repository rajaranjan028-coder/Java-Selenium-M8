package exceptionHandling;

class InvaildMarksException extends Exception{

	
	private static final long serialVersionUID = 9L;
	
	  public InvaildMarksException(String mgs) {
		
		  super(mgs);
	}
	  
}



public class MainClassStudentMarks {

	public static void main(String[] args) throws InvaildMarksException {
		
		int marks= 0;
	    
		if(marks>=0 && marks<=100) {
			
			System.out.println("Marks accepted");
		}else {
			
			throw new InvaildMarksException("Invalid marks entered");
		}
	
	}
}
