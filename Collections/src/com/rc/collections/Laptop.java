package com.rc.collections;

public class Laptop implements Comparable<Laptop>{
	
	String brand;
    Double price;
    int ram;
    
       public Laptop(String brand, Double price, int ram) {
		super();
		this.brand = brand;
		this.price = price;
		this.ram = ram;
	}

       
       public int compareTo(Laptop l) {
    	   return this.ram - l.ram;
       }
	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", price=" + price + ", ram=" + ram + "]";
	}
       
	
}
