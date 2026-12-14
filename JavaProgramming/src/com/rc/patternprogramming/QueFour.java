package com.rc.patternprogramming;
public class QueFour {
	public static void main(String[] args) {
		int n=5;
		for(int i=0;i>=n;i--) {
			for(int j=n-i;j>=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
