package com.rc.patternprogramming;
public class QueNine {
      public static void main(String[] args) {
    	  //hexadecimal to decimal
//		String str="4D2";
		// n stair, 1-2 at a time,  111,222
		String helper="0123456789ABCDEF"; int n=1234;  String res=" ";
	    while(n>0) {
	    	int rem=n%16;
	    		res=helper.charAt(rem)+res;
	    		n/=16;
	    }
	    
	    System.out.println(res);
	}
}
