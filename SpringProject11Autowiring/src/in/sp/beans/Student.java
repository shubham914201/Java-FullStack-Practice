package in.sp.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {
      private String name; 
      private int rollno;
      
      @Autowired
      @Qualifier("createAddress2")
      private Address addr;
      public void setName(String name) {
    	  this.name=name;
      }
      
      public void setRollNo(int rollno) {
    	  this.rollno=rollno;
      }
      
      public void setAddress(Address addr) {
    	  this.addr=addr;
      }
      public  void display() {
    	  System.out.println("name: "+name+" rollno: "+rollno+ " addr: "+addr);
      }
}
