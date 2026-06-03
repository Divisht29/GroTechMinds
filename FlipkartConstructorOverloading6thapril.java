package module1;

public class FlipkartConstructorOverloading6thapril {
	
	FlipkartConstructorOverloading6thapril(int a)
	{
		System.out.println("This is exported");
	}
	
	FlipkartConstructorOverloading6thapril(){
		
		System.out.println("This is hybrid");
	}
	public static void main(String[] args) {
		
		new FlipkartConstructorOverloading6thapril();
	//	FlipkartConstructorOverloading6thapril F1=	new FlipkartConstructorOverloading6thapril(200);
		new FlipkartConstructorOverloading6thapril(200);
			
		
	//	whenever in our class we have non static method we will follow this method but 

		//FlipkartConstructorOverloading6thapril F1=	new FlipkartConstructorOverloading6thapril(200);
// when we have constructor we just need to follow second role
	
	}
}
