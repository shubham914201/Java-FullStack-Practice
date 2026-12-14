package com.rc.PolymorphismExample2;
public class Car extends Vechile {
	@Override
    public void start() {
    	System.out.println("Car started");
    }
	@Override
    public void stop() {
  	  System.out.println("car stoped");
    }
}
