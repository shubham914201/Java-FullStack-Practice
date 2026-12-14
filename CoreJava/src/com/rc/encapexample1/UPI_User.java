package com.rc.encapexample1;

import java.util.Scanner;

public class UPI_User {
    private double balance=56000;
    private double totalAmt=10000;
    private final int userpin=1234;
    
    public double getBalance() {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter pin to check balance: ");
    	int pin=sc.nextInt();
    	if(userpin==pin) {
    		return this.balance;
    	}else {
    		System.out.println("invalid pin");
    	}
    	return -1.0;
    	
    }
    
    public void setMoneyTransfer(double amt) {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter pin to transfer money: ");
    	int pin=sc.nextInt();
    	if(userpin==pin) {
    		System.out.println("rs: "+amt+" paid");
    		this.totalAmt=this.totalAmt-amt;
    		System.out.println("your remaining balance: "+this.totalAmt);
    	}else {
    		System.out.println("invalid pin");
    	}
    }
}
