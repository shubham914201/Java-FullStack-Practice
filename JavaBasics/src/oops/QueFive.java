package oops;
class Rectangle{
	int l,b;
	public int perim() {
		return 2*(l+b);
	}
	public int area() {
		return l*b;
	}
}
public class QueFive {
public static void main(String[] args) {
	Rectangle r=new Rectangle();
	r.l=10;
	r.b=4;
	System.out.println(r.perim());
	System.out.println(r.area());
}
}
