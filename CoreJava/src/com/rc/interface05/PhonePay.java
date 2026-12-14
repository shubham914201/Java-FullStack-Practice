package com.rc.interface05;

public class PhonePay implements Payment{
	
	public void scanQr() {
		  System.out.println("scan Qr");
	}
    public void doPayment() {
    	System.out.println("phonePay by QR");
    }

}
