package module1;

public class MathProgram {
	public static void main(String[] args) {
		
		int s= Math.addExact(45, 75);
		System.out.println(s);
		
		long t =Math.subtractExact(40987989899l , 67897897979l);
		System.out.println(t);
		
		System.out.println(Math.multiplyHigh(4098798989L, 67897897979l));
		System.out.println(Math.multiplyExact(7898989l, 78));
		int max =Math.max(678, 987);
		System.out.println(max);
		
		
		System.out.println(Math.abs(-789)); // it will give you always positive number value
		System.out.println(Math.sqrt(100));  // it will give you square root value
		System.out.println(Math.PI);
		System.out.println(Math.random());  // it will give you random number everytime it will change 
	}

}
