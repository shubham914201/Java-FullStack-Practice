package in.sp.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;
import in.sp.beans.Subject;
@Configuration
public class SpringConfigFile {
    @Bean 
	public Student createStudent() {
		
//    	Student s=new Student(101, "shubham kumar", createAddress(), createSubject());
    	Student s=new Student();
    	s.setRollno(1);
        s.setName("shubham kumar");
//        s.setSubject(createSubject());
//        s.setAddress(createAddress());
    	return s;
	}
    
    @Bean
    public Address createAddress() {
//    	Address addr=new Address(1, "blr", 123);
    	
    	Address addr=new Address();
    	addr.setCity("blr");
    	addr.setHouseno(1234);
    	addr.setPincode(9870);
    	return addr;
    }
    
    @Bean
    public Subject createSubject() {
    	Subject s=new Subject();
    	
    	List<String> subjects=new ArrayList<>();
    	
    	subjects.add("java");
    	subjects.add("python");
    	subjects.add("c++");
    	s.setSubjects(subjects);
    	
    	return s;
    }
}
