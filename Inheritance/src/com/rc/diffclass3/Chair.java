package com.rc.diffclass3;

public class Chair extends Product{
       int noofleg;
       String color;
       
       Chair(String brand, double price,int noofleg, String color){
    	   super(brand, price);
    	   this.noofleg=noofleg;
    	   this.color=color;
       }
       
       public void disC() {
    	   System.out.println( this.brand);
    	   System.out.println( this.price);
    	   System.out.println( this.noofleg);
    	   System.out.println( this.color);
       }
}
