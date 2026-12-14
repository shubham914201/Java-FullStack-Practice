package com.rc.assignment02;

public class Mobile {
      String brand;
      String color;
      double price;
      
      Battery battery=new Battery("Lithium", 5000);
      public Mobile(String brand, String color, double price) {
    	  this.brand=brand;
    	  this.color=color;
    	  this.price=price;
      }
      
 

	public void display2() {
    	  System.out.println(this.brand+" mobile of color: "+this.color+" and price: "+this.price+" is calling");
      }
}
