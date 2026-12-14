package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean
     public Address createAddress() {
    	 Address addr= new Address();
          addr.setHouseno(100);
          addr.setCity("vijaynagar");
          addr.setPincode(9876);
          
          return addr;
          
     }
	
	@Bean
    public Student createStudent() {
		Student s= new Student();
         s.setRollno(100);
         s.setName("shubham kumar");
         s.setAddress(createAddress());
         
         return s;
         
    }
}
