package com.rc.equalsexample;

public class Pen {
     double price;
     
     
     public Pen(double price) {
    	 this.price=price;
     }
     public String toString() {
    	 return "pen price: "+this.price;
     }
     
     public boolean equals(Object o) {
    	 Pen p=(Pen)o;
    	 
    	 if(o instanceof Pen) {
    		 return this.price==p.price;
    	 }
    	 
    	 return false;
     }
     public static void main(String[] args) {
		Pen p1=new Pen(10.0);
		Pen p2=new Pen(20.0);
		
		System.out.println(p1);
		System.out.println(p2);
		
		System.out.println(p1.equals(p1));
		System.out.println(p2.equals(p1));
	}
}
