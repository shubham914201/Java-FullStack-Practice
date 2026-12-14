package com.rc.interface01;

public class Mobile implements Electronics {
	@Override
	public void switchOn() {
		System.out.println("Mobile is switched off");
	}

	@Override
	public void switchOff() {
		System.out.println("Mobile is switched off");
	}
}
