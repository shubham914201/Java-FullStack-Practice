package com.rc.exceptionsexamples;

import java.util.InputMismatchException;
import java.util.Scanner;

public class QueThree {
public static void main(String[] args) {
	Scanner sc=null;
	
	int a=0,b=0;
	
	try {
		a=sc.nextInt();
		b=sc.nextInt();
//		System.out.println("to exit");
//		System.exit(1);
	}catch(NullPointerException e ) {
		System.out.println(e.getMessage());
	}finally {
		
		System.out.println("finally class");
		try {
			sc.close();
		}catch(NullPointerException e) {
			System.out.println(e.getMessage());
		}
		
		
		System.out.println("scanner class closed");
	}
	
	int res=a+b;
	System.out.println(res);
}
}
