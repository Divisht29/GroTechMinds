package module1;

public class MethodOverloadingAdditionProgram3rdApril2 {

	void add (int a, int b) {   //these all are non static methods
		int c=a+b;
		System.out.println(c);
	}
	
	 void add (int b, double a) {
		
		double c = a+b;
		System.out.println(c);
		
		
	}
	 void add ( double a, double b) {
		
		double c = a+b;
	System.out.println(c);
	}
	
	 void add (double a , int b) {
		
		double c = a+b;
		System.out.println(c);
		
	}
	public static void main(String[] args) {
		
		MethodOverloadingAdditionProgram3rdApril2 Ap = new MethodOverloadingAdditionProgram3rdApril2();
		
		Ap.add (74,26);
		Ap.add(1.1,90);
		Ap.add(1.1,90.9);
		
	}
}
