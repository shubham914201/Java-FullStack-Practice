package com.rc.interface05;

public class Main {
     public static void main(String[] args) {
	   accessObject(new PhonePay());
	   accessObject(new Gpay());
		
	}
     
     public static void accessObject(Payment p){
 		p.scanQr();
 		p.doPayment();
 	}
}
