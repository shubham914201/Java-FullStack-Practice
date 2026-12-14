package com.rc.interface_assign_07;

public class Animal implements Walk, Swim{
       @Override
       public void swim() {
    	   System.out.println("animal swims");
       }
	@Override
	public void walk() {
		// TODO Auto-generated method stub
		 System.out.println("aniaml swims" );
	}
}
