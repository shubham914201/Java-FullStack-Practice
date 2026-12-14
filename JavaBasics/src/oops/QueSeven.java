package oops;
import java.util.*;
class Circle{
	int r;
	public double perim() {
		return 2*Math.PI*r;
	}
	public double area() {
		return Math.PI*r*r;
	}
}
public class QueSeven {
public static void main(String[] args) {
	Circle cr=new Circle();
	cr.r=10;
	System.out.println(cr.perim());
	System.out.println(cr.area());
}
}
