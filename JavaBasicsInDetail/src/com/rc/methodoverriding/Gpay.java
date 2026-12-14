package com.rc.methodoverriding;

public class Gpay extends PaymentApp {
   public void doPayment() {
	   super.doPayment();
	   System.out.println("through Gpay");
   }
}
