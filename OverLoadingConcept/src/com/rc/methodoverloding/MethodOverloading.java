package com.rc.methodoverloding;

public class MethodOverloading {
	
	   public void doPayment() {
		   System.out.println("COD");
	   }
	   
	   public void doPayment(String upi) {
		   System.out.println("UPI: "+upi);
	   }
	   
	   public void doPayment(double wallet) {
		   System.out.println("wallet "+wallet);
	   }
       public static void main(String[] args) {
          MethodOverloading m1=new MethodOverloading();
          m1.doPayment();
          m1.doPayment("9142015689@ybl");
          m1.doPayment(5000.0);
	}
}
