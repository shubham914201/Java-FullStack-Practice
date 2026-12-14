package com.rc.aggregation01;

public class Main {
        
        
        public static void main(String[] args) {
        	Bag b=new Bag("MI",2);
        	Book book=new Book("ABCD","Shubham");	
        	System.out.println(b.brand);
        	System.out.println(b.noofcompartment);
        	if(b.book!=null) {
        		 System.out.println(b.book.name+" "+b.book.author);
        		 System.out.println();
        		 
        	}else {
        		System.out.println("book is not inside the bag");
        	}
        	
//        	   System.out.println(b.book.author);
//        	   System.out.println(b.book.noOfPgs);
		}
     
}// student w id, bike
//  MObile w battery, sim
