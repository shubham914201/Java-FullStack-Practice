package com.rc.methodoverriding01;

public class Square  extends Shape {
        int s;
        public Square(int s) {
        	this.s=s;
        }
      
		public void calAr() {
        	super.calArea();
        	double ar=s*s;
        	System.out.println("square ar:"+ar);
        }
}
