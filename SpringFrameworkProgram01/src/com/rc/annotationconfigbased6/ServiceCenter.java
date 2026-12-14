package com.rc.annotationconfigbased6;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("Singleton")
public class ServiceCenter {
	
	    Car car;
	    
	    public ServiceCenter(Car car) {
	    	this.car=car;
	    }
      public void wash() {
    	  System.out.println("washing vechile");
//    	  car.start();
      }
}
