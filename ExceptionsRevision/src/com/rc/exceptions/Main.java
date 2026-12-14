package com.rc.exceptions;

public class Main {
    public static void main(String[] args) {
		Bank b=new Bank();
		
		try {
			b.withdraw(15000);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
