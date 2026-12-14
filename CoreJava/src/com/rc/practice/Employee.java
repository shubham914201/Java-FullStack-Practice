package com.rc.practice;

public class Employee {
      int id;
      String name;
      
      public Employee(int id,String name) {
    	  this.id=id;
    	  this.name=name;
      }
     
      
      public boolean equals(Object o) {
    	  Employee e=  (Employee)o;
    	  
    	  if(e.id==this.id && e.name.equals(this.name)) {
    		  return true;
    	  }else {
    		  return false;
    	  }
      }
	
}
