package com.rc.annotationconfigbased4;

import org.springframework.stereotype.Component;

@Component
public class JS implements Department{
	@Override
	public void inrolCources() {
    	System.out.println("inrol in JS");
    }
	public void payFee() {
		System.out.println("fee is 200000 lacs");
	}
}
