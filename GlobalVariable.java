package module1;

public class GlobalVariable {
	
	static int Noofdaysinyear=365;
	int z =156 ;// GlobL VARIABLE
public static void main(String[] args) {
	
	
	int a =10;//declaration
	System.out.println(a);// Utilization
	
	
	
	a =19;
	System.out.println(a);
	
	
	System.out.println(Noofdaysinyear);
	GlobalVariable g1= new GlobalVariable();
	System.out.println(g1.z);
}

                    
                 
}	

// here we are calling instance variable inside static method by object creation