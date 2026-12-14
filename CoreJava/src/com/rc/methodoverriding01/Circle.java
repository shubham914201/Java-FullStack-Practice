package com.rc.methodoverriding01;

public class Circle extends Shape {
            int r;
            public Circle(int r) {
            	this.r=r;
            }
            
            public void calAr() {
            	super.calArea();
            	double ar=3.14*r*r;
            	System.out.println("circle ar:"+ar);
            }
            	
            
}
