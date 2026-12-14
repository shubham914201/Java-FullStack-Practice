package com.rc.student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		 ApplicationContext context= new ClassPathXmlApplicationContext("studentcourse.xml"); 
		
		 
		 Student s= context.getBean(Student.class);
		 
		 System.out.println(s.getsname()+" studing in "+s.getCourse().getCourse()+ "course");
	}
}