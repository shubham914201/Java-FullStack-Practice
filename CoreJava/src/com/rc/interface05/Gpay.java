package com.rc.interface05;

public class Gpay implements Payment{
	public void scanQr() {
		  System.out.println("scan Qr");
	}
  public void doPayment() {
  	System.out.println("Gpay by QR");
  }
}
