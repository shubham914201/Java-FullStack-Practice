package com.rc.methodoverriding;

public class MainClass {
	public static void main(String[] args) {
		Gpay g=new Gpay();
		g.doPayment();
		
		PhonePay p=new PhonePay();
		g.doPayment();
	}
}
