package Inheritance;
class EkClass{
	int a;
	EkClass(int a){
		this.a=a;
	}
	public int getA() {
		return a;
	}
}
class DoClass extends EkClass{
	DoClass(int a){
		super(a);
	}
}
public class This_Super {
public static void main(String[] args) {
//	EkClass e=new EkClass(100);
	DoClass d=new DoClass(5);
	System.out.println(d.getA());
}
}
