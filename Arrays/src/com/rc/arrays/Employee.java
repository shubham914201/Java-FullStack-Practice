package com.rc.arrays;
public class Employee {
	
	  String name;
	  double  sal;
	  int age;
	
	public Employee(String name, double sal, int age) {
		this.name = name;
		this.sal = sal;
		this.age = age;
	}
	
	public void getDet() {
		System.out.println(this.name+" "+this.sal+" "+this.age);
	    	
	}

}
