package interface_concept;

interface  B {
	
	void add();

}

class A implements B{
	
	public void add() {
		
		System.out.println("I am add method");
	}

   public static void main(String[] args) {
	   
	   A a=new A();
	   a.add();
   }
}
