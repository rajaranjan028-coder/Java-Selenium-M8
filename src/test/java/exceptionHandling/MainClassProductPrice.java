package exceptionHandling;

class InvaildPriceException extends Exception{

	
	private static final long serialVersionUID = 7l;
	
	public InvaildPriceException(String mgs){
		super(mgs);
	}
}


public class MainClassProductPrice {
       
	public static void main(String[] args) throws InvaildPriceException {
		
		
		double price=-90;
		
		if(price<=0) {
			
			throw new InvaildPriceException("Invalid Product Price"); 
		}else {
			
			System.out.println("Price is valid");
		}
	
		

	}
}