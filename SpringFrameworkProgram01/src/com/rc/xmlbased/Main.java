package com.rc.xmlbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
public static void main(String[] args) {
	ApplicationContext context=new ClassPathXmlApplicationContext("com/rc/resources/studentaddress.xml");
	
	Student s=context.getBean(Student.class);
	
	s.disylayDetails();
}
}
