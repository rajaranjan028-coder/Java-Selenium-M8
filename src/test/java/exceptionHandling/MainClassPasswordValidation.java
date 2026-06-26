package exceptionHandling;

class WeakPasswordException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public WeakPasswordException(String mgs) {
		
		super(mgs);
	}
}





public class MainClassPasswordValidation {
  
	public static void main(String[] args) throws WeakPasswordException {
		
		String password="Avgfdfh";
		
		if(password.length()<6) {
			
			throw new WeakPasswordException("Password is too weak");
		}
		else {
			
			System.out.println("Password accepted");
		}
	}
}
