package com.rc.patternprogramming;
public class QueEieght {
     public static void main(String[] args) {
		String res=""; int orgNo=1234;
		
		while(orgNo>0) {
			int d=orgNo%16;
			if(d<=9) {
				res=d+res;
			}else {
				char c=(char)(55+d);
				res=c+res;
			}
			orgNo/=16;
		}
		
		System.out.println(res);
	}
}
