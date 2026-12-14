package com.rc.xmlbased;

public class Student {
  private String name;
  private double marks;
  private Address address;
  
  public Student(String name,double marks) {
	  this.name=name;
	  this.marks=marks;
  }
  
  public void setAddress(Address address) {
	  this.address=address;
  }
  
  public void disylayDetails() {
	  System.out.println("student name: "+this.name);
	  System.out.println("student marks: "+this.marks);
	  System.out.println(" address: "+address);
  }
}
