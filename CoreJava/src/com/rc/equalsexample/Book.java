package com.rc.equalsexample;

public class Book {
	String name;
    int no_of_pgs;
    String author;
    public Book(String name, int noofPgs, String author) {
		
		this.name = name;
		this.no_of_pgs = no_of_pgs;
		this.author = author;
	}
	
    public String toString() {
    	return "name: "+name+" noOfPgs: "+no_of_pgs+" author: "+author;
    }
    
    public boolean equals(Object o) {
    	
    	if(o instanceof Book) {
    		Book b=(Book)o;
    		return this.name.equals(b.name) && this.no_of_pgs==b.no_of_pgs && this.author.equals(b.author);
    	}
    	
    	return false;
    }
    public static void main(String[] args) {
		Book b1=new Book("xyz",5000,"aaa");
		Book b2=new Book("qwr",10000,"aaa");
		
		System.out.println(b1);
		System.out.println(b2);
		
		System.out.println(b1.equals(b2));
		System.out.println(b2.equals(b1));
	}
    
}
