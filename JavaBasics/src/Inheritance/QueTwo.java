package Inheritance;
class A1{
	int x=10;
	void f1() {
		System.out.println("f1 method");
	}
}
class B1 extends A1{
	int y=20;
	void f2() {
		f1();
		System.out.println("f2 method");
		System.out.println(x);
	}
}
public class QueTwo {
public static void main(String[] args) {
	B1 obj=new B1();
	obj.f2();
	System.out.println(obj.y);
}
}
