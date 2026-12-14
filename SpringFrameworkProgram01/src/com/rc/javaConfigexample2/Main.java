package com.rc.javaConfigexample2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
     public static void main(String[] args) {
    	 ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
    		
    	 Mobile m=context.getBean(Mobile.class);
    	 System.out.println(m);
	}
}
