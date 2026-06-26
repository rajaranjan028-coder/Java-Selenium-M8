package type_casting;

class Animal2{
	
	 static void noise() {
	    	
	    	System.out.println("Animal Noise.........");
	    }
	
}

class Cat2 extends Animal2{
	
	  static  void noise() {
	    	
	    	System.out.println("Meow................");
	    }
	
}

class Dog2  extends Animal2{
	
	  static void noise() {
	    	
	    	System.out.println("Bark................");
	    }
}

class  Lion2 extends Animal2{
	
	  static  void noise() {
	    	
	    	System.out.println("Roar..................");
	    }
}

public class UpCastingPart2 {

	public static void main(String[] args) {
	/*	
		 Animal2 a = new Animal2();
		 a.noise();
		 
		 Animal2 c = new Cat2();
		 c.noise();
		 
		 Animal2 d = new Dog2();
		 d.noise();
		 
		 Animal2 l= new Lion2();
		 l.noise();
		 
		 System.out.println("\n==========================================\n");
		 
		 
		 Animal2 q= new Animal2();
		 q.noise();
	
	     q = new Cat2();
	     q.noise();
	     
	     q = new Dog2();
	     q.noise();
	     
	     q = new Lion2();
	     q.noise();

	*/
	}
}	
	
/*
 * Why this happens (simple words)
Because:
🔴 Static methods belong to CLASS, not OBJECT.

So Java uses:

reference_variable_type.method()


NOT:

new_object_type.method()

---------------------------------------	
One-line Summary

Static + Upcasting:

Reference decides

Non-static + Upcasting:

Object decides	
 */
	
	
	
	
	
	
	
	
	
