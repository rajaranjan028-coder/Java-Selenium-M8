package selenium;

class M8{
	int i=0;
	    M8(){
	    	this("7");
	    	System.out.println("I am cons fro M8 ");
	    }
	    
	    M8(int i){
	    	System.out.println(i);
	    	this.i=i;
	    }
	    M8(String i){
	    	System.out.println(i);
	    }
	    void get() {
	    	System.out.println(i);
	    }
	    
}
class Student extends M8{
	
}
public class ThisAndSuper {
      public static void main(String[] args) {
		
    	  Student stud= new Student();
	      stud.get();
      }
}
