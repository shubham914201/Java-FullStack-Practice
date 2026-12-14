package Inheritance;
class Base1{
	Base1(){
		System.out.println("I am a constructor");
	}
	Base1(int x){
		System.out.println("I am an overloaded constructor with value of x as:"+x);
	}
}
class Derived1 extends Base1{
	Derived1(){
		System.out.println("I am a derived class Constructor");
	}
	Derived1(int x,int y){
		super(x);
		System.out.println("I am an overloaded constructor with value of y as:"+y);
	}
}
class childOfDerived extends Derived1{
	childOfDerived(){
		System.out.println("I am a child of derived constructor");
	}
	childOfDerived(int x,int y,int z){
		super(x,y);
		System.out.println("I am a child of derived constructor with value of z as:"+z);
	}
}
public class InherLecTwo {
	public static void main(String[] args) {
//		 Derived1 d=new Derived1(10,20);
		 childOfDerived cd=new childOfDerived(10,20,30);
	}
       
}
