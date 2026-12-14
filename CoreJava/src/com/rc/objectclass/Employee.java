package com.rc.objectclass;

public class Employee {
	int id;
	String name;
	
	public Employee(int id, String name) {
		this.id=id;
		this.name=name;
	}
	
	public String toString() {
		return this.id+" "+this.name;
	}
    public static void main(String[] args) {
		Employee e=new Employee(101, "xyz");
		Employee e1=new Employee(102, "qwr");
		System.out.println(e.toString());
		System.out.println(e1.toString());
		System.out.println(e);    // implicitly calling toString() method
		System.out.println(e1);   // implicitly calling toString() method
		
	}
}
