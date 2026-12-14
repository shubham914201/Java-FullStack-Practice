package com.rc.interface01;

public class Fan implements Electronics {
	@Override
	public void switchOn() {
		System.out.println("Fan is switched on");
	}

	@Override
	public void switchOff() {
		System.out.println("Fan is switched off");
	}
}
