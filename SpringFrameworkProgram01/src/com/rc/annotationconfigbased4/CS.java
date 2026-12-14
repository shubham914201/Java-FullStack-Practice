package com.rc.annotationconfigbased4;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class CS implements Department{
	@Override
    public void inrolCources() {
    	System.out.println("inrol in cs");
    }
	public void payFee() {
		System.out.println("fee is 200000 lacs");
	}
}
