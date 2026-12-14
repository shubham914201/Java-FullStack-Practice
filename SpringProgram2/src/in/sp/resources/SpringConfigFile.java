package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Student;

@Configuration
public class SpringConfigFile {
     @Bean("stdObj1") 
	public Student stdId1() {
		Student std=new Student();
		     std.setName("Shubham");
		     std.setRollNo(101);
		     std.setEmail("svkshubham9142@gamil.com");
		     
		     return std;
	}
     
     @Bean("stdObj2") 
 	public Student stdId2() {
 		Student std=new Student();
 		     std.setName("Gullu");
 		     std.setRollNo(102);
 		     std.setEmail("gullu@gamil.com");
 		     
 		     return std;
 	}
}

