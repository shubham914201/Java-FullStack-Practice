package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.sp.beans.Student;
import in.sp.resources.SpringConfigFile;

public class Main {
       public static void main(String[] args) {
		ApplicationContext context= new AnnotationConfigApplicationContext(SpringConfigFile.class);
	       
		Student s=(Student)context.getBean("stdObj1");
		
		Student s1=(Student)context.getBean("stdObj2");
		    s.display();
		    s1.display();
       }
}
