package com.rc.projecttwo;

public class Main {
     public static void main(String[] args) {
		Animal a=new Animal("cow");
		Consumer c=new Consumer("Ramesh");
		Product p=new Product("milk");
		
		 Quantity q1=p.mlkQuantity(4);  // set qnty
		
		 c.getMilk(a,q1,p);  // getting in consumer class
	}
}
