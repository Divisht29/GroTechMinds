package module1;

public class FlipkartAdditionfromDifferentClass6thapril {

	
	public static void main(String[] args) {
		
		
		// how to call static methods of different class
		MethodOverloadingAdditionProgram3rdApril.add(74, 96); 
		MethodOverloadingAdditionProgram3rdApril.add(76,8.06);
		
		
		
// how to call no static methods of different class
		MethodOverloadingAdditionProgram3rdApril2 Ap = new MethodOverloadingAdditionProgram3rdApril2();
		
		Ap.add (74,26);
		Ap.add(1.1,90);
		Ap.add(1.1,90.9);
		
		// so we have two different class of addtiion whatever methods we have in 	 AdditionProgram3rdApril	we can call them direftly by just how we call methods
         // this class we have 
	}
}
