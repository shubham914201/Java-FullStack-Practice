package com.rc.propertyfile3;

public class MainClass {
     public static void main(String[] args) {
		CrudOperation.loadAndGetConnection();
		
		Student s=new Student(1,"Raj",90.0);
		
		CrudOperation.fetchData();
		
		CrudOperation.closeConnection();
	}
}
