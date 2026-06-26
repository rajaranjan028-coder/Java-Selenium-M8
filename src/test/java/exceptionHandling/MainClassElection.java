package exceptionHandling;

class AgeException extends Exception{
	
	
	private static final long serialVersionUID = 1613138557566879064L;
	

	AgeException(String mgs){
		super(mgs);
	}
}

public class MainClassElection {
   
	public static void main(String[] args) throws AgeException{
		
		int age=17;
		
		if(age<18) {
			
			throw new AgeException("Under Age 18 not eligible to vote ");
		}else {
			
			System.out.println("Enjoy Voting..........");
		}
	}
}
