package com.rc.custom;

public class Main {
   public static void main(String[] args) {
	 try { 
		 
		 m1();
	 
	   
	 }catch(Exception e) {
		 e.printStackTrace(); 
	 }
   }

public static void m1() {
	throw new ExampleSixCustomException();
   }
}
