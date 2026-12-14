package com.rc.exceptionsexamples;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Multcatchblks {
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	System.out.println("Array size: ");
    try {
    	int size=sc.nextInt();
    	int[] ar=new int[size];
    	
    	for(int i=0;i<ar.length;i++) {
    		System.out.println(10%ar[i]);
    	}
    }catch(InputMismatchException e) {
    	System.out.println(e.getMessage());
    }catch(ArithmeticException e) {
    	System.out.println(e.getMessage());
    }catch(Exception e) {
    	System.out.println(e.getMessage());
    }finally {
    	
//    	try {
    		sc.close();
//    	}
//    catch(NullPointerException e) {
//    		System.out.println(e.getMessage());
//    	}
    	
    	System.out.println("sc closed");
    }
}
}
