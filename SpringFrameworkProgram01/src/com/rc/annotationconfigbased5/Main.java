package com.rc.annotationconfigbased5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	
	public static void main(String[] args) {
	
      ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
      Mobile m1=context.getBean(Mobile.class);
     
      Mobile m2=context.getBean(Mobile.class);
      
      m1.setBrand("apple");
      m2.setBrand("vivo");
      
     System.out.println(m1.getBrand());
     System.out.println(m2.getBrand());
	}
      
}
