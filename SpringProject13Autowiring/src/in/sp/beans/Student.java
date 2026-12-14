package in.sp.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	private String name; 
    private int rollno;
    
    private Address address;
    public void setName(String name) {
  	  this.name=name;
    }
    
    public void setRollNo(int rollno) {
  	  this.rollno=rollno;
    }
    
    public void setAddress(Address address) {
    	System.out.println("internally setter method DI is used");
  	  this.address=address;
    }
    public  void display() {
  	  System.out.println("name: "+this.name+" rollno: "+rollno+ " addr: "+address);
    }

	
}
