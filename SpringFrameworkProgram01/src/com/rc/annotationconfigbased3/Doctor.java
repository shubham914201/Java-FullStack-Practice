package com.rc.annotationconfigbased3;

import org.springframework.stereotype.Component;

@Component
public class Doctor {
	public void consult() {
		System.out.println("consulting doctor");
	}
}
