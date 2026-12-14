package com.rc.encapsulation;

public class Company {
   public static void main(String[] args) {
	Employee e=new Employee();
	
	System.out.println(e.getName());
	System.out.println(e.getSalary());
	e.setName("Rohan sir");
	e.setSalary(500000.0);
	System.out.println(e.getName());
	System.out.println(e.getSalary());
	
}
}
