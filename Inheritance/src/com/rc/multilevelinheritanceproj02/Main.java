package com.rc.multilevelinheritanceproj02;

public class Main {
        public static void main(String[] args) {
			Gpay pay=new Gpay();
			Whatsapp wp=new Whatsapp();
			
			pay.login();
			pay.doPayment();
			pay. viewPaymentHistory();
			
			wp.login();
			wp.doPayment();
			wp.
			viewStatus();
		}
}
