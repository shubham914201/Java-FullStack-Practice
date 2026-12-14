package com.rc.strings;

public class QueThreeScp {
    public static void main(String[] args) {
		String s1="java";
		String s2=new String("java");
		String s3=new String("java");
		String s4=s3;
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));
		System.out.println(s2.intern()==s3.intern());
		
		System.out.println(s1==s2.intern());
		
		System.out.println(s3==s4);
		System.out.println(s3.equals(s4));
	}
}
