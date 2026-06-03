package module1;

public class Flipkart6thAprilConstructor2 {
	
	Flipkart6thAprilConstructor2(){
		
		System.out.println("This is my constructor");
	}
	
	static void add() {
		
		System.out.println("this is my static method");
	}

	void sub() {
		
		System.out.println("This is my non -static method");
	}
	
	public static void main(String[] args) {
		
		Flipkart6thAprilConstructor2 f1=new Flipkart6thAprilConstructor2(); // this willl call my constructor
		f1.sub(); //This is will call by non static  because we are calling it though by reference variable
		add(); // this will call static  because we can call the static method by its name
		
		
		
		
		// Static method can be call anywhere but non static method we cannnot call at first we need to create object afor that
	}
}
