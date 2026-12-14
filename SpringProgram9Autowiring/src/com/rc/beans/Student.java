package com.rc.beans;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	private String name;
    private int rollno;
    
    @Autowired
    private Address address;
	public void setName(String name) {
		this.name = name;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
//	public void setAddress(Address address) {
//		this.address = address;
//	}
    
	public void display() {
		System.out.println("name: "+name+" rollno: "+rollno+" address: "+address);
	}
}
