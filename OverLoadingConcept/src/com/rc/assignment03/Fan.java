package com.rc.assignment03;

public class Fan {
       String brand;
       String color;
       double price;
       Wings w;
       public Fan(String brand, String color, double price, Wings w){
    	   this.brand=brand;
    	   this.color=color;
    	   this.price=price;
    	   
       }
       
       public void display() {
    	   System.out.println(this.brand+" fan of color: "+this.color+" and price: "+this.price+" has wings: "+w.noOfWings);
       }
}
