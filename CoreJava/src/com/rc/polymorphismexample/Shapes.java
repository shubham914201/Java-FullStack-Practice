package com.rc.polymorphismexample;

public class Shapes {
	
         public void calArea(double r)
         {    
        	 System.out.println(3.14*r*r);
         }
         public void calArea(int l, int b)
         {
        	 System.out.println(l*b);
         }
         public void calArea(int s)
         {
        	 System.out.println(s*s);
         }
         public void calArea(double b, double h)
         {
        	 System.out.println(0.5*b*h);
         }
}
