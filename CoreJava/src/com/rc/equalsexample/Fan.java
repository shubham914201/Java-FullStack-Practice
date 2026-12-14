package com.rc.equalsexample;

import java.util.Objects;

public class Fan {
      public Fan(String brand, int noofwings, double price) {
		
		this.brand = brand;
		this.noofwings = noofwings;
		this.price = price;
	}
	String brand;
      int noofwings;
      double price;
      
      public String toString() {
    	  return "brand: "+this.brand+"noofwing: "+noofwings+"price: "+price;
      }
	@Override
	public int hashCode() {
		
	   return 15;	

	}
	@Override
	public boolean equals(Object o) {
		
		Fan f=(Fan)o;
		if(o instanceof Fan) {
			return this.brand.equals(f.brand) && this.noofwings==f.noofwings && this.price==f.price;
		}
		
		return false;
	}
	
	
	public static void main(String[] args) {
		Fan f1=new Fan("havels", 3,1000.0);
		Fan f2=new Fan("havels", 4,2000.0);
		
		System.out.println(f1);
		System.out.println(f2);
		System.out.println(f1.equals(f2));
		System.out.println(f2.equals(f1));
		System.out.println(f1.hashCode());
		System.out.println(f2.hashCode());
	}
	
}
