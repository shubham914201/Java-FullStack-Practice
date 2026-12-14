package com.rc.interface_assign05;

public class Car implements Brake, Accelerate{
     public void useBrake() {
    	   System.out.println("use brake to stop");
     }
     public void useAccelerate() {
    	   System.out.println("use accelerator to accelerate");
     }
	
}
