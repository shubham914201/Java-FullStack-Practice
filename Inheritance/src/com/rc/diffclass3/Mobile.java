package com.rc.diffclass3;
public class Mobile extends Product{
       int ram;
       int storage;
       
       Mobile(String brand, double price,int ram,int storage){
    	   super(brand,price);
    	   this.ram=ram;
    	   this.storage=storage;
       }
       
       public  void disM() {
    	   
    	   System.out.println( this.brand);
    	   System.out.println( this.price);
    	   System.out.println( this.ram);
    	   System.out.println( this.storage);
       }
}
