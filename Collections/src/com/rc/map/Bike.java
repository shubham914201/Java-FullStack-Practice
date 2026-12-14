package com.rc.map;

public class Bike {
      
	Integer bikeno;
	String brand;
	String color;
	
	Bike(Integer bikeno, String brand, String color){
		this.bikeno=bikeno;
		this.brand=brand;
		this.color=color;
	}
	
	@Override
	public String toString() {
		return this.bikeno+" "+ this.brand+" "+this.color;
	}
}
