package com.rc.arrays;

import java.util.Scanner;

public class Program {
      public static void main(String[] args) {
    	  
    	  Scanner sc=new Scanner(System.in);
//		int a[]=new int[5];
//		String s[]=new String[10];
//		System.out.println("address of reference a"+a);
//		System.out.println("default value of a "+a[0]);
//		System.out.println("length of a: "+a.length);
//		System.out.println("address of reference s"+s);
//		System.out.println("default value of s "+s[0]);
//		System.out.println("length of s: "+s.length);
		
//		for(int i=0;i<s.length;i++) {
//			System.out.println(s[i]);
//		}
//		
		String s1[]=new String[5];
		
		for(int i=0;i<s1.length;i++) {
			   s1[i]=sc.next();
		}
		

		for(int i=0;i<s1.length;i++) {
			   System.out.println(s1[i]);
		}
		
		
//		for(String s1:s ) {
//			System.out.println(s1);
//		}
	}
}
