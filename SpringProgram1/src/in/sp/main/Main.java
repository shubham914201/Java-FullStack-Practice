package in.sp.main;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.beans.Student;
//import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
	     String config_loc="in/sp/resources/applicationContext.xml";
		 ApplicationContext context= new ClassPathXmlApplicationContext(config_loc); 
		 
		 Student s= (Student)context.getBean("stdId");   // accessing the object from bean ()we dont need 
                                                         //to create object manually of student class
		  s.display();
		 
		 Student s1= (Student)context.getBean("stdId1");
		  
		  s1.display();
	}
      
}
