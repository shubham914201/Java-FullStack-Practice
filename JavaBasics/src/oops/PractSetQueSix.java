package oops;
import java.util.*;
class Sphere1{
	int r;
	public Sphere1(int r) {
		this.r=r;
	}
	public int getRadius() {
		return r;
	}
	public double getArea() {
		return 4*Math.PI*r*r;
	}
	public double getVol() {
		return (4/3)*Math.PI*r*r*r;
	}
}
public class PractSetQueSix {
public static void main(String[] args) {
	Sphere1 sph=new Sphere1(4);
	System.out.println(sph.getArea());
	System.out.println(sph.getVol());
}
}
