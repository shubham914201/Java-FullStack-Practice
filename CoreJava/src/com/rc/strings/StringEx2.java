package com.rc.strings;

public class StringEx2 {
   public static void main(String[] args) {
	   String s=" a s f "; String s1="";
	   s=s.toLowerCase();
	   for(int i=0;i<s.length();i++) {
			if(i==0 && s.charAt(i)!=' ') {
				s1= s1+(char)(s.charAt(i)-32);
			}else if(s.charAt(i)!=' '&& s.charAt(i-1)==' '){
				s1= s1+(char)(s.charAt(i)-32);
			}
		}
	   
	   System.out.println(s1);
		   
}
}
