package com.rc.assignment;

public class Car {
        String brand;
        String color;
        int model;
        
        Engine e;
        Car(String brand, String color,int model){
        	this.brand=brand;
        	this.color=color;
        	this.model=model;
        }
        
         void drive() {
        	 System.out.println("start driving with brand: "+brand+" , color: "+color+" model: "+model);
         }
         
         {
        	 this.e=new Engine("BH6",120);
         }
}
