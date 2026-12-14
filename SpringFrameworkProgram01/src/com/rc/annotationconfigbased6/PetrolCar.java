package com.rc.annotationconfigbased6;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PetrolCar implements Car{
	public void start() {
		System.out.println("PetrolCar started");
	}
    public void fillFuel() {
    	    System.out.println("fill petrol in car");
    }
    public void stop() {
    	System.out.println("PetrolCar stoped");
    }
}
