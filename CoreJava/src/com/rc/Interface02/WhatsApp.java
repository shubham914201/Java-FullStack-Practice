package com.rc.Interface02;

public class WhatsApp implements ChattingApp, PaymentApp {
	@Override
         public void sendMessage() {
        	 System.out.println("messaging with whatsapp");
         }
	@Override
         public void doPayment() {
        	 System.out.println("paying with whatsapp");
         }
}
