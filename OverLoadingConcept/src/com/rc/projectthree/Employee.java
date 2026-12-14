package com.rc.projectthree;

public class Employee {
    String employee;
	public Employee(String employee) {
		this.employee=employee;
	}
	
	public void getLaptop(Laptop l,Manager m) {
		System.out.println(this.employee+" code in "+l.laptop+" laptop given by the manager "+m.manager);
	}
}
