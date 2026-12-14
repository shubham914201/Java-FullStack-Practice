package com.rc.interface_assign_06;

public class PremiumUserCheckOut implements CardPayment,UPIPayment {
	public void processTransiction(double trans) {
		System.out.println("tansiction of ₹"+trans+ " done");
	}
	
	public void verifyCardPayment() {
		System.out.println("trans by Card");
	}
	
	public void verifyUPIPayment() {
		System.out.println("trans by upi");
	}

	
}
