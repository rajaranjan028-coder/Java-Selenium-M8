package abstraction;


interface Student1{
	
	void study();
	
}

class Physics implements Student1{
	
	 public void study() {
		 System.out.println("Study Physics");
	 }
}

public class MainClass1 {
	
	 public static void main(String[] args) {
		
		 Physics p=new Physics();
		 p.study();
	}

}
