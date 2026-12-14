package com.rc.wrapper;

public class WrapperExample2 {
   public static void main(String[] args) {
	//  autounboxing example
	   
	   Integer a=10; 
//	   int b=a;
	   
	   int b=a.intValue();
	   
	   System.out.println(b);
	   
	   System.out.println(a.toString());
}
}
