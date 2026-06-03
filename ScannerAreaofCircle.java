package module1;

import java.util.Scanner;

public class ScannerAreaofCircle {
	
	final static double pi =3.14;
	public static void main(String[] args) {
		
		
		Scanner s1 = new Scanner(System.in);
		
		System.out.println("Please enter the value of radius");
		
		double r =s1.nextDouble();
		System.out.println("Area of circle");
	      double area = pi*r*r;
		System.out.println(area);
		
		
		s1.close();
	}

}
