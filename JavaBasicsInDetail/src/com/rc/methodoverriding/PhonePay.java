package com.rc.methodoverriding;

public class PhonePay extends PaymentApp {
		   public void doPayment() {
			   super.doPayment();
			   System.out.println("through PhonePay");
		   }
		}

