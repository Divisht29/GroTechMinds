package module1;

public class Class1stAprilNestedIfelse {

	public static void main(String[] args) {

		int a = 10;
		int b = 200;
		int c = 30;

		if (a < b) { // if this wrong then this whole if block will not work onlylast one will execute

			System.out.println("ststement 1");

			if (b < c) {
				System.out.println("statement 3");

			} else {

				System.out.println("Statement 4");
			}
		} else {
			System.out.println("ststement 2");
		}
	}
}
