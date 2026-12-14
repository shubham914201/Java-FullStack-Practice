package com.rc.methodoverriding01;
public class Main {
   public static void main(String[] args) {
	Circle c=new Circle(5);
	Rectangle r=new Rectangle(2,5);
	Square s=new Square(8);
	
	c.calAr();
	r.calAr();
	s.calAr();
}
}
