package com.rc.constructorChainingexample;

public class Mobile {
	 int id;
	 String brand;
	 double price;
	 String color;
     Mobile(int id, String brand){
    	  this.id=id;
    	  this.brand=brand;
      }
     Mobile(int id, String brand,double price){
    	 this(id,brand);
    	 this.price=price;
     }
     Mobile(int id, String brand,double price, String color){
    	 this(id,brand,price);
    	 this.color=color;
     }
     
     public static void main(String[] args) {
		Mobile m1=new Mobile(01,"BMD",8000000,"mate Black");
		System.out.println(m1.id+" "+m1.brand);
		System.out.println(m1.price+" "+m1.color);
	}
}
