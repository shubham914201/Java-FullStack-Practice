package com.rc.encapsulation;

import java.io.Serializable;

// Bean class                 // public class
public class Employee implements Serializable  //  implements serializable
    {
    private String name;                  //private variables
    private double salary;
    Employee(){};                         //  zero parameterized constructor
    public String getName() {             // getter method
    	return this.name;
    }
    public double getSalary() {           
    	return this.salary;
    }
    
    public void setName(String name) {    // setter method
    	this.name=name;
    }
    
    public void setSalary(double salary) {
    	this.salary=salary;
    }
	
}
