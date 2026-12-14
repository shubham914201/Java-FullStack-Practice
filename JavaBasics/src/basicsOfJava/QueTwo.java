package basicsOfJava;
class A1{
	private static int x=10;
	static int getX() {
		return x;
	}
}
public class QueTwo {
public static void main(String[] args) {
	System.out.println(A1.getX());
}
}
