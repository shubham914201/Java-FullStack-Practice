package com.rc.projectthree;

public class Main {
     public static void main(String[] args) {
		Employee e=new Employee("Sanjay");
		Manager m=new Manager("Sanakar");
		Laptop l=new Laptop("Lenovo");
		
		Laptop l1=m.giveLaptop(l);
		
		e.getLaptop(l1,m);
		
	}
}
