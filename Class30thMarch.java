package module1;


public class Class30thMarch {

	
//	static void MorningMesssage() {
//		
//		System.out.println(" hello bye okey bye ");
//	}
//	public static void main(String[] args) {
//		MorningMesssage();
//		System.out.println("Wewlcome to batch 67 bu gro tech minds");
//		MorningMesssage(); // we can change the position of this message also above our main method like i did above
//		
//		// if any method is static we can call directly in static main method thatswhy we wrote morningmessage 
//	}
	
	// Second program
	
	
  static void add() {
	  System.out.println("Addition");
	  
  }
	static void subtract() {
		add();  // we can call any static method into any static method now we just have to call subtract method  first add will initilize then subtract will initilize generally we don't do this 
		 System.out.println("Subtraction");
	}
 static void multiplication() {
	 
	 System.out.println("Multiplication");
 }
	
	public static void main(String[] args) {
		
		System.out.println("Hello are you");
		subtract();
		multiplication();
		
	}
}
