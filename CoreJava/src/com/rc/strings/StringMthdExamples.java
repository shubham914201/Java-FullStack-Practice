package com.rc.strings;

public class StringMthdExamples {
     public static void main(String[] args) {
		String str="  it is a pen   ";
		
		char ch[]=str.toCharArray();
		char ch1[]= {'a','b'};
		int ar[]= {1,2};
		
		System.out.println(ch);
		System.out.println(ch);
		System.out.println(ar);
		System.out.println(str.trim());
		String s[]=str.split(" ");
		
		for(int i=0;i<s.length;i++) {
		System.out.print(s[i]);
		}
		
		String str1="lenovo  asdf";
		
		
		       
		int cnt=0;
		System.out.println(str1.charAt(0));
		for(int i=0;i<str1.length();i++) {
			if(i==0 && str1.charAt(i)!=' ') {
				cnt++;
			}else if(str1.charAt(i)!=' '&& str1.charAt(i-1)==' '){
				cnt++;
			}
		}
		
		System.out.println("cnt of words: "+cnt);
		
		
		
		
	}
}
