package Inheritance;
class Base{
	int x;
	public int getX() {
		return x;
	}
	public void setX(int x) {
		System.out.println("setting x");
		this.x=x;
	}
}
class Derived extends Base{
	int y;
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y=y;
	}
}
public class InherLecOne {
public static void main(String[] args) {
	Derived d=new Derived();
	d.setY(12);
	d.setX(10);
	System.out.println(d.getY());
	System.out.println(d.getX());
}
}
