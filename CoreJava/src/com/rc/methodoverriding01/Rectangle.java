package com.rc.methodoverriding01;

public class Rectangle extends Shape {
        int l,b;
        public Rectangle(int l,int b) {
        	this.l=l;
        	this.b=b;
        }
        public void calAr() {
        	super.calArea();
        	double ar=3.14*l*b;
        	System.out.println("rectangle ar:"+ar);
        }

}
