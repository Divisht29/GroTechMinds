package module1;

public class GlobalVariable2 {
	
	static int Noofdaysinyear=365;
	int z = 456; // GlobL VARIABLE
public static void main(String[] args) {
	
	
	Noofdaysinyear=100;
	
	//this is how you can update the global variable value
	System.out.println(Noofdaysinyear);
	
	
	
	GlobalVariable2 gv = new GlobalVariable2();
	
	         System.out.println(gv.z);
	
	//to call non static Globle varibale we need to create object and have to call by reference variable
	
	
	
//	int a =10;//declaration
//	System.out.println(a);// Utilization
//	
//	
//	
//	a =19;
//	System.out.println(a);
//	
//	
//	System.out.println(Noofdaysinyear);
//	GlobalVariable2 g1= new GlobalVariable2();
//	System.out.println(g1.z);
//}
}
                    
                 
}	