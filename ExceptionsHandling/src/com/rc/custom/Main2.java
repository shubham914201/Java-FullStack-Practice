package com.rc.custom;

public class Main2 {
     public static void main(String[] args) {
    	 try {
		m1();
    	 }catch(Exception e) {
    		 e.printStackTrace();
    	 }
	}
     
     public static void m1() {
    	 throw new AgeInvalidException("invalid excep");
     }
}
