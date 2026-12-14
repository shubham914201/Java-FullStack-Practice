package com.rc.exceptionsexamples;

import java.util.Scanner;

public class QueFour {
public static void main(String[] args) {
	
Scanner sc=null;
	
	int a=0,b=0;
	
	try {
		a=sc.nextInt();
		b=sc.nextInt();
	}catch(NullPointerException e ) {
		System.out.println(e.getMessage());
	}finally {
		sc.close();
		System.out.println("scanner class closed");
	}
	
	int res=a+b;
	System.out.println(res);
}
}
