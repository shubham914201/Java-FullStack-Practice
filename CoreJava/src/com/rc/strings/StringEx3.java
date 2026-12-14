package com.rc.strings;

public class StringEx3 {
   public static void main(String[] args) {
	String s="java";
//	String s1="java";
//	
//	System.out.println(s.hashCode());
//	System.out.println(s.hashCode()==s1.hashCode());
//	
//	System.out.println(s.compareTo(s1));
//	System.out.println(s.compareTo(s1));
	
	String s1=new String("java");
	String s2=s1.intern();
	System.out.println(s.equals(s1));
	System.out.println(s==s1);
	System.out.println(s2==s);
	
	try {
	System.out.println(s.indexOf('af'));
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}
