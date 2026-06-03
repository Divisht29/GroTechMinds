package module1;

import java.util.Scanner;

public class ScannerProgram {
	
	public static void main(String[] args) {
		
		Scanner s1 = new Scanner(System.in); // to accept the input
		
		String Firstname =   s1.next();  // firstname is local variable because its declared inside the method
		  int a=             s1.nextInt();
		  float b=           s1.nextFloat();
		  byte c=            s1.nextByte();
		  boolean d=         s1.nextBoolean();
		  String fullname =  s1.nextLine();
		
		
	}

}
