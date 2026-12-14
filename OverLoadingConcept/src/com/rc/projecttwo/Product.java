package com.rc.projecttwo;

public class Product {
        
	String product;
	public Product(String product) {
		this.product=product;
	}
	
	 public Quantity mlkQuantity(double q) {
		 Quantity q1=new Quantity(q);
		 
		 return q1;
	 }
}
