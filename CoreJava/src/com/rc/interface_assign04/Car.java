package com.rc.interface_assign04;

public class Car extends Vechile implements Brake, Accelerate {
     public void useBrake() {
    	 System.out.println("use brake to stop the car");
     }
     public void useAccelerator() {
    	 System.out.println("use Accelerator to  accelerate the car");
     }
//	public void start() {
//		// TODO Auto-generated method stub
//		
//	}
}
