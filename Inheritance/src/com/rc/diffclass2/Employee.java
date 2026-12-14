package com.rc.diffclass2;

public class Employee extends Person{
      int id;
      double sal;
      
      Employee(int age, String name,int id, double sal){
    	  super(age,name);
    	  this.id=id;
    	  this.sal=sal;
      }

	
}
