package com.rc.javaConfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class MainClass {
	
	public static void main(String[] args) {
		
	ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
	
	Bank b= (Bank)context.getBean(Bank.class);
     System.out.println(b);
     b.createAccount();
}
}
