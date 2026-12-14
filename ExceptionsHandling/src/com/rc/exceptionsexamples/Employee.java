package com.rc.exceptionsexamples;

public class Employee {
	int id=10;
    public static void main(String[] args) {
    	
    	System.out.println("Start");
		Employee e1=null;
		
		try {
			System.out.println(e1.id);
		}catch(Exception e) {
//			System.out.println("Exception handled");
			System.out.println(e.getMessage());
		}
		System.out.println("Stop");
		
	}
}
