package com.rc.objectclassex01;

public class Mobile {
	String brand;
    double price;
    int ram;
    int strg;
     public Mobile(String brand, double price, int ram, int strg) {
		super();
		this.brand = brand;
		this.price = price;
		this.ram = ram;
		this.strg = strg;
	}
	@Override
	public String toString() {
		System.out.println("brand: "+this.brand);
		System.out.println("price: "+this.price);
		System.out.println("ram: "+this.ram);
		System.out.println("strg: "+this.strg);
		
		return "";
	}
	
	public static void main(String[] args) {
		Mobile m1=new Mobile("vivo",25000.0,6,128);
		Mobile m2=new Mobile("Oppo",30000.0,8,256);
		
		System.out.println(m1);
		System.out.println(m2);
	}
	
     
     
}
