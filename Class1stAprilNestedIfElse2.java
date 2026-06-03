package module1;

public class Class1stAprilNestedIfElse2 {

	
	public static void main(String[] args) {
		
		int a = 10;
		int b = 200;
		int c = 30;
		
		if (a>b)  // 10>100 false
		{
			System.out.println("statement 3"); // print 3
			if (c==b) { // 30 == 200
				System.out.println("Statement 5");
			}
		}
		else if(b!=c) { // true this will print
			System.out.println("statement 6");
			
		}
		
		else {
			
			System.out.println("statement2");
			if (c==30) {
				System.out.println("statement 1");
			}
		}
	}
	
}
