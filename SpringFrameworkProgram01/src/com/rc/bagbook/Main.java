package com.rc.bagbook;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		Bag b=context.getBean(Bag.class);
		b.getBrand();
		b.getBook().setBook("java");
		
		
		System.out.println(b);
		
	}
}
