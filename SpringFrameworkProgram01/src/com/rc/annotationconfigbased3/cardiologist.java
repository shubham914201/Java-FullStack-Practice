package com.rc.annotationconfigbased3;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class cardiologist extends Doctor{
	@Override
	public void consult() {
		System.out.println(" patient is consulting w cardiologist");
	}
}
