package com.rc.abstrationex01;
public abstract class Product {
       String brand;
       double price;
       Product(String brand,double price){
    	   this.brand=brand;
    	   this.price=price;
       }
       public abstract void buyProduct();
}
