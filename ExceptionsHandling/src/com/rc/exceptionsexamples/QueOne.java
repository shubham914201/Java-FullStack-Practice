package com.rc.exceptionsexamples;

import java.util.Scanner;

public class QueOne {
       public static void main(String[] args) {
		
    	   Scanner sc=new Scanner(System.in);
    	   
    	   try{
    	   System.out.println("enater a: ");
    	   int a=sc.nextInt();
    	   System.out.println("enater b: ");
    	   int b=sc.nextInt();
    	   
    	   System.out.println(a/b);
    	   }
    	   catch(ArithmeticException e) {
    		   e.printStackTrace();
    	   }
    	   
    	   IndexOutOfBoundsException o=new  ArrayIndexOutOfBoundsException();
	}
}
