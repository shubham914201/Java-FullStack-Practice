package com.rc.patternprogramming;

public class QueOne {
      public static void main(String[] args) {
    	  int n=8;
    	  for(int x=0;x<=n/2;x++) {
		 for(int i=n/2;i>=0;i--) {
			System.out.print("*");
		 }
		for(int j=n/2;j<=n;j++) {
			System.out.println("*");
		}
    	  }
	}
}
