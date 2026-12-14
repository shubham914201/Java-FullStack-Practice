package oops;
import java.util.*;
class Cylinder{
	private int radius;
	private int height;
	public int getRadius() {
		return radius;
	}
	public void setRadius(int radius) {
		this.radius = radius;
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	public double area() {
		return 2*Math.PI*radius*radius + 2*Math.PI*radius*height;
	}
	public double vol() {
		return Math.PI*radius*radius*height;
	}
}
public class PractSetQueOne {
public static void main(String[] args) {
	Cylinder cy=new Cylinder();
	cy.setRadius(10);
	System.out.println("radius of cylinder is "+ cy.getRadius());
	cy.setHeight(15);
	System.out.println("height of cylinder is "+cy.getHeight());
	System.out.println(cy.area());
	System.out.println(cy.vol());
}
}
