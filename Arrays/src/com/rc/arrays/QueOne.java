package com.rc.arrays;

public class QueOne {
     public static void main(String[] args) {
		// store marks
    	 double marks[]= {70.0, 80.0,90.0,75.0,95.0};
    	 
    	 mark(marks);
    	
	}
     
     public static void mark(double marks[]) {
    	 
    	 System.out.print("marks: ");
    	 for(double mark:marks) {
    		 System.out.print(mark+" ");
    	 }
     }
}
