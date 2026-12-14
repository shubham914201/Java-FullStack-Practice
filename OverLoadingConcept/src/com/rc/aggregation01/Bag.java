package com.rc.aggregation01;

public class Bag {
     String brand;
     int noofcompartment;
     Book book;
	public Bag(String brand, int noofcompartment) {
	
		this.brand = brand;
		this.noofcompartment = noofcompartment;
	}
	
	public void insertBook(Book book) {
		this.book=book;
	}
}
// brand, comprtmnt