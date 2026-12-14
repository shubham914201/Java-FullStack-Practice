package com.rc.interface_assign_06;
public class Main {
      public static void main(String[] args) {
		PremiumUserCheckOut usrChkOut=new PremiumUserCheckOut();
		
		usrChkOut.processTransiction(2400.0);
		usrChkOut.verifyCardPayment();
		
		usrChkOut.processTransiction(1400.0);
		usrChkOut.verifyUPIPayment();
		
	}
}
