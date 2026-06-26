package type_casting;

class Animal{
	
	    void noise() {
	    	
	    	System.out.println("Animal Noise.........");
	    }
	
}

class Cat extends Animal{
	
	    void noise() {
	    	
	    	System.out.println("Meow................");
	    }
	
}

class Dog  extends Animal{
	
	    void noise() {
	    	
	    	System.out.println("Bark................");
	    }
}

class  Lion extends Animal{
	
	    void noise() {
	    	
	    	System.out.println("Roar..................");
	    }
}

public class UpCasting {

	public static void main(String[] args) {
		
		 Animal a = new Animal();
		 a.noise();
		 
		 Animal c = new Cat();
		 c.noise();
		 
		 Animal d = new Dog();
		 d.noise();
		 
		 Animal l= new Lion();
		 l.noise();
		 
		 System.out.println("\n==========================================\n");
		 
		 
		 Animal q= new Animal();
		 q.noise();
	
	     q = new Cat();
	     q.noise();
	     
	     q = new Dog();
	     q.noise();
	     
	     q = new Lion();
	     q.noise();
	}
}	
	
	
	
	
	
	
	
	
	
	
	
