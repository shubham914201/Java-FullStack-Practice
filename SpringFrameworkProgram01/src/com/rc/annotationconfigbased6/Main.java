package com.rc.annotationconfigbased6;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
      public static void main(String[] args) {
		  ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		  
		  Car c= context.getBean(DieselCar.class);
		  
		  c.start();
		  c.fillFuel();
		  c.stop();
		  
	}
}
