package Inheritance;
class A{
	int x=10;
	void f1() {
	System.out.println("f1 method");
	}
}
class B extends A{
	int y=20;
	void f2() {
    System.out.println("f2 method");
	}
}
public class QueOne {
public static void main(String[] args) {
	B obj=new B();
	obj.f1();
	obj.f2();
	System.out.println(obj.x);
	System.out.println(obj.y);
	
}
}
