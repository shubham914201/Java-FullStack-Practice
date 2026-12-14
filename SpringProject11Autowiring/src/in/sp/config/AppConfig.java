package in.sp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;
@Configuration
public class AppConfig {
    
	@Bean
	public Address createAddress1() {
		Address addr=new Address();
		addr.setCity("blr");
		addr.setHouseNo(10);
		addr.setPinCode(505567);
		
		return addr;
	}
	
	@Bean
	public Address createAddress2() {
		Address addr=new Address();
		addr.setCity("Delhi");
		addr.setHouseNo(11);
		addr.setPinCode(101234);
		
		return addr;
	}
	
	@Bean
	public Student createStudent() {
		Student s1=new Student();
		
		s1.setName("Shubham Kumar");
		s1.setRollNo(123);
//		s1.setAddress(createAddress2());
		
		return s1;
	}
}
