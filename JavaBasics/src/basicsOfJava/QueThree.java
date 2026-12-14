package basicsOfJava;
class A2{
	private A2() {
		System.out.println("A cons");
	}
	static void create(){
		A2 a=new A2();
	}
}
public class QueThree {
public static void main(String[] args) {
//	A2 a=new A2();
//	System.out.println();
	A2.create();
}
}
