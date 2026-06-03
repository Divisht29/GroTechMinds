package module1;

public class MethodOverloadingAdditionProgram3rdApril {

	static void add (int a, int b) {
		int c=a+b;
		System.out.println(c);
	}
	
	static void add (int b, double a) {
		
		double c = a+b;
		System.out.println(c);
		
		
	}
	static void add ( double a, double b) {
		
		double c = a+b;
	System.out.println(c);
	}
	
	static void add (double a , int b) {
		
		double c = a+b;
		System.out.println(c);
		
	}
	public static void main(String[] args) {
		
		add (74,26);
		add(1.1,90);
		add(1.1,90.9);
		
	}
}
