package com.rc.vechile;

public class Vechile {
    private String brand;
    private double price;
    private Engine engine;
    
    public Vechile(String brand, double price, Engine engine) {
    	this.brand=brand;
    	this.price=price;
    	this.engine=engine;
    }
    
    public String getBrand(String brand) {
    	return brand;
    }
}
