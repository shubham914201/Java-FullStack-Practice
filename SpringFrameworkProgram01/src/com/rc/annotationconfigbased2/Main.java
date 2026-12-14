package com.rc.annotationconfigbased2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
     public static void main(String[] args) {
		ApplicationContext context= new AnnotationConfigApplicationContext(AppConfig.class);
		
		Truck t=context.getBean(Truck.class);
		
		t.started();
	}
}
