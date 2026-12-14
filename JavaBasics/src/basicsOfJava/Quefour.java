package basicsOfJava;
class A3{
	private A3() {
		System.out.println("A cons");
	}
	static int x;
	static {
		A3 a=new A3();
	}
}
public class Quefour {
public static void main(String[] args) {
	System.out.println(A3.x);
}
}
