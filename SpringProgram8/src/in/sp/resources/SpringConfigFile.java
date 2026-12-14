package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean
     public Address createAddress() {
    	 Address addr= new Address(1234, "Vijaynagar", 9870);
       
          
          return addr;
          
     }
	
	@Bean
    public Student createStudent() {
		Student s=new Student(10,"Shubham Kumar", createAddress());
         
         return s;
         
    }
}
