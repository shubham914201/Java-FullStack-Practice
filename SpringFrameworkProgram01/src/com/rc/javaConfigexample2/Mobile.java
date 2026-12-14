package com.rc.javaConfigexample2;

import org.springframework.stereotype.Component;

@Component
public class Mobile {
	
	private String brand;
    private double price;
    private Sim sim;
       public Mobile(String brand, double price, Sim sim) {
		
		this.brand = brand;
		this.price = price;
		this.sim = sim;
	}
	@Override
	public String toString() {
		return "Mobile [brand=" + brand + ", price=" + price + ", sim=" + sim + "]";
	}
       
       
	
       
}
