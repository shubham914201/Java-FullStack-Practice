package com.rc.annotationconfigbased4;

import org.springframework.stereotype.Component;

@Component
public class Mechanical implements Department{
	public void inrolCources() {
    	System.out.println("inrol in ME");
    }
	public void payFee() {
		System.out.println("fee is 200000 lacs");
	}
}
