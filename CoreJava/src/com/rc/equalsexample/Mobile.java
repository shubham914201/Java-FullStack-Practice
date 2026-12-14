package com.rc.equalsexample;
public class Mobile {
    String brand;
    double price;
    
    public Mobile(String brand, double price) {
    	this.brand=brand;
    	this.price=price;
    }
    
    public String toString() {
    	return "brand: "+brand+" price: "+price;
    }
    
    public boolean equals(Object o) {
    	if(o instanceof Mobile) {
    		Mobile m=(Mobile)o;
    		return this.brand.equals(m.brand) && this.price==m.price;
    	}
    	
    	return false;
    }
    
    public static void main(String[] args) {
		Mobile m1=new Mobile("sumsung", 25000.0);
		Mobile m2=new Mobile("sumsung", 25000.0);
		
		System.out.println(m1);
		System.out.println(m2);
		
		System.out.println(m1.equals(m2));
		System.out.println(m2.equals(m1));
		
	}
}

//  create a class as book
