package com.rc.practice;

public class Payment {
	   String upi;
	   
       int pay;
       public Payment(String upi,int pay ) {
    	   this.upi=upi;
    	   this.pay=pay;
    	   
    	   System.out.println(this.upi+" "+this.pay);
       }
       public static void main(String[] args) {
		   new Payment("phonepay", 10000);
		   new Payment("gpay", 5000);
		   
		     
		     
	}
}
