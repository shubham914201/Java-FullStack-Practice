package exceptions; //Try Catch exceptions
public class Lec1 {
public static void main(String[] args) {
	int a=1000;
	int b=0;

	try {
		int c=a/b;
		System.out.println("The result is "+c);
	}
	catch(ArithmeticException e) {
		System.out.println("we failed to divide. Reason: ");
		System.out.println(e);
	}
}
}
