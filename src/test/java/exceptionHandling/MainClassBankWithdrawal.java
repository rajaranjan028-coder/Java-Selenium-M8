package exceptionHandling;

class InsufficientBalanceException extends Exception{


	private static final long serialVersionUID = 1L;
	
	 public InsufficientBalanceException(String mgs) {
		super(mgs);
	}
	
}


public class MainClassBankWithdrawal {

	public static void main(String[] args) throws InsufficientBalanceException {
		
		double bankBlance=5000;
		double withdraw=4678;
		
		 if(bankBlance<withdraw) {
			 
			 throw new InsufficientBalanceException("Insufficient Blance");
		 }else {
			 
			 System.out.println("Withdrawal Successful");
		 }
	}
}
