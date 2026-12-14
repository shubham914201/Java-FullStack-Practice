package com.rc.annotationconfigbased3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		Hospital h = context.getBean(Hospital.class);
		h.getDoctor().consult();
	}
}
