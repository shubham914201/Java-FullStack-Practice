package com.rc.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.rc.beans.Address;
import com.rc.beans.Student;
@Configuration
public class SpringConfigFile {
	 @Bean
     public Address createAddress() {
    	 Address addr=new Address();
    	     addr.setHouseno(123);
    	     addr.setCity("vijaynagar");
    	     addr.setPincode(1234);
    	       
    	     return addr;
     }
     @Bean
     public Student createStdudent() {
    	 Student std=new Student();
    	     std.setRollno(1234);
    	     std.setName("shubham kumar");
//    	     std.setAddress(createAddress());
    	     
    	     return std;
     }
}
