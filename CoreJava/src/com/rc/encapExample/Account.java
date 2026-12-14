package com.rc.encapExample;

public class Account {
   private String holdername;
   private double balance;
   
    public String getHoldername() {
	return this.holdername;
    }
     public void setHoldername(String holdername) {
	 this.holdername = holdername;
    }
    public double getBalance() {
	return this.balance;
    }
   public void setBalance(double balance) {
	   
	  if(balance>=0 && balance%100!=0) {
		  System.out.println("valid balance");
		  this.balance = balance;
	  }else {
		  System.out.println("invalid balance");
	  }
	
  }
}
