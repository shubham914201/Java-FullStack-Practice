package com.rc.exceptionsexamples;

public class QueTwo {
    public static void main(String[] args) {
		int ar[]= {1,2,3,4,5};
		
		System.out.println("start");
		System.out.println(ar.length);
		System.out.println(ar[2]);
		
		try {
			System.out.println(ar[7]);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("stop");
	}
}
