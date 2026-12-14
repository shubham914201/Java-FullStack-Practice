package com.rc.methodoverriding;

public class WhatsApp2 extends WhatsApp1{
	@Override
	public void message(){
		super.message();
    	 System.out.println("send photos and videos");
 	}
     }

