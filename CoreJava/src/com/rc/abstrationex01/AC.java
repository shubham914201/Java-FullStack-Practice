package com.rc.abstrationex01;

public class AC {
        double templmt;
        String color;
        
        AC(String brand, double price,double templmt,String color){
        	super();
        	this.templmt=templmt;
        	this.color=color;
        }
        
        public void buyProduct() {
        	System.out.println("buy ac with templmt: "+this.templmt+" and color: "+color);
        }
}
