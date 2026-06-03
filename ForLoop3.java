package module1;

public class ForLoop3 {
	
public static void main(String[] args) {
	
	
	for(int a =1;a<3;a++) {
		
		for (int j=1;j<3;j++) {
			
			System.out.println(a);
			System.out.println(j);
		}
		
	}
}

}


//a=1,true, j=1,true=  a=1j=1; the control will go to inner forloop
//a=1,true , j=2 true a=1and j=2 ;now the control goto inner fprllop
//a=1 true ,j=3 false come out of the loop now it will go to out
//a=2,true ,j=1.true  a =2.j=1
//a=2,true ,j=2.true  a =2.j=2
//a=2,true, j=3 false 
//a=3, false

