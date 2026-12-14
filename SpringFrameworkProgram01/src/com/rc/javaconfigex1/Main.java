package com.rc.javaconfigex1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.rc.javaConfig.Bank;

public class Main {
	public static void main(String[] args) {
	
	ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
	
	   Airport a=context.getBean(Airport.class);
	   
	   a.checkIn();
  }
}
