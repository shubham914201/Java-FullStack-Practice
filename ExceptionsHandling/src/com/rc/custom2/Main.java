package com.rc.custom2;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) throws EmailInvalidException {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter email: ");
	String email=sc.next();
	
	if(email!=null) {
		email.endsWith("gmail.com");
	}else {
		throw new EmailInvalidException("invalid email ");
	}
}
}
