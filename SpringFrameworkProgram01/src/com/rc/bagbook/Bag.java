package com.rc.bagbook;

import org.springframework.stereotype.Component;

@Component
public class Bag {
	 private String brand;
     private Book book;
     
     public Bag(Book book) {
    	 
    	 this.book=book;
     }
     
     public void setBrand(String brand) {
    	 this.brand=brand; 
     }
     
     public String getBrand() {
    	 return this.brand; 
     }
     
     public Book getBook() {
    	 return this.book;
     }

     @Override
     public String toString() {
         return "Bag brand: " + brand + ", " + book;
     }
     
}   // use @Value to set value
