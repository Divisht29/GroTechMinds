 package module1;

public class MethodOverloading3rdapril {
	
	
	static void login (long mobileno)
	{
		System.out.println("Login using Mobile Number");
	}
	
	static void  login (String emailid)
	{
		System.out.println("Login using EmailId");
	}
	
	
	public static void main(String[] args) {
		
		login ("Divisht29@gmail.com");
		login(88008055249l);
		
	}
	
	

}
