package Inheritance;
class A4{
	int a;
	public int harry() {
		return 4;
	}
	public void meth2() {
		System.out.println("I am a meth2 of class A");
	}
}
class B4 extends A4{
	@Override
	public void meth2() {
		System.out.println("I am a meth2 of class B");
	}
}
public class InherLecThree {
public static void main(String[] args) {
	 A4 a=new A4();
     a.meth2();
     
     B4 b=new B4();
     b.meth2();
}
}
