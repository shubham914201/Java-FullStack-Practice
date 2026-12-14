package com.rc.methodoverriding;

public class WhatsApp3 extends WhatsApp2{
	@Override
	public void message() {
		super.message();
   	 System.out.println("send a stickers ");
	}
}
