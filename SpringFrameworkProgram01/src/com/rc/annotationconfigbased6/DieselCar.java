package com.rc.annotationconfigbased6;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class DieselCar implements Car{
	public void start() {
		System.out.println("DieselCar started");
	}
    public void fillFuel() {
    	    System.out.println("fill Diesel in car");
    }
    public void stop() {
    	System.out.println("DieselCar stoped");
    }
}
