package com.rc.exceptions;

public class InsufficientFund extends Exception{
        InsufficientFund(String msg){
        	super(msg);
        }
}

class Bank {
	double balance=10000;
	
	void withdraw(int amt) throws InsufficientFund {
		if(balance<amt) {
			throw new InsufficientFund("not enough fund");
		}
	}
}