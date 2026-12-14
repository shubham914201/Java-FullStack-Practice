package com.rc.constructorchaining;

public class Employee {
      Employee(){
    	  System.out.println("constructor 1");
      }
      
      Employee(int a){
    	  this();
    	  System.out.println("constructor 2");
      }
      public static void main(String[] args) {
		Employee e=new Employee();  // this print constr 1
		Employee e1=new Employee(10);  // this print constr 1 constr 2
	}
}
