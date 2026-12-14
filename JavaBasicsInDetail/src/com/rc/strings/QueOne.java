package com.rc.strings;

public class QueOne {
       public static void main(String[] args) {
		String str="hello, & % $     bro how r     1 2  3  u         ";
		String s[]=str.split("\\s+");
		int length=s.length;
		System.out.println(length);
	}
}
