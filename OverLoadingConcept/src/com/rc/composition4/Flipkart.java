package com.rc.composition4;

import com.rc.constructoroverloading.main;

public class Flipkart {
	String username;
    int password;
    Product p;
       public Flipkart(String username,int password, Product p) {
    	   this.username=username;
    	   this.password=password;
    	   this.p=p;  
       }
       
       {
    	   this.p=new Product(101,"Nothing","mobile");
       }
       
       public static void main(String[] args) {
    	   Product p=new Product(101,"Nothing","mobile");
    	   Flipkart f=new Flipkart("Shubham",1234,p);
    	   
		}
       
       public void searchProduct(int pid,String name,String ptype) {
    	   p.pid=pid;
    	   p.name=name;
    	   p.ptype=ptype;
    	   
    	   System.out.println("");
       }
}
