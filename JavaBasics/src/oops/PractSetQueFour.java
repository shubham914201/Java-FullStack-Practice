package oops;
class Rectangle2{
	int r;
	int h;
	public Rectangle2() {
		this.r=4;
		this.h=10;
	}
	public Rectangle2(int r,int h) {
		this.r=r;
		this.h=h;
	}
	public int getRadius() {
		return r;
	}
	public int getHeight() {
		return h;
	}
}
public class PractSetQueFour {
public static void main(String[] args) {
	Rectangle2 rect=new Rectangle2(10,20);
	System.out.println(rect.getRadius());
	System.out.println(rect.getHeight());
}
}
