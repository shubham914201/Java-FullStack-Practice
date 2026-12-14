package in.sp.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Value("Shubham Kumar")
	private String name;
	@Value("101")
    private int rollNo;
	@Value("svkshubham9142@gmail.com")
    private String email;
    
 
	public String getName() {
		return name;
	}
	
	
	public void setName(String name) {
		this.name = name;
	}
	public int getRollNo() {
		return rollNo;
	}
	
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void display() {
	     System.out.println("name: "+name+" rollNo: "+rollNo+" email: "+email);
	}
}
