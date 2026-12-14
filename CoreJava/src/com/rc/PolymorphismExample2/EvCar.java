package com.rc.PolymorphismExample2;
public class EvCar extends Vechile{
	@Override
    public void start() {
 	   System.out.println("Ev car started");
   }
	@Override
   public void stop() {
 	  System.out.println("Ev car stoped");
   }
}
