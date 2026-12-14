package Abstraction;
abstract class Parent2{
	public Parent2() {
		System.out.println("contructor of parent2");
	}
	public void sayHello() {
		System.out.println("Hello");
	}
	abstract public void greet();
	abstract public void greet2();
}
class Child2 extends Parent2{
	public void greet() {
		System.out.println("good morning");
	}
	public void greet2() {
		System.out.println("good afternoon");
	}
}
abstract class Child3 extends Parent2{
	public void th() {
	System.out.println("jajdxjbcjbajdc");
	}
}
public class AbsLecOne {
public static void main(String[] args) {
//       Parent2 p=new Parent2();
       Child2 c=new Child2();
//       Child3 c3=new Child3();
}
}
