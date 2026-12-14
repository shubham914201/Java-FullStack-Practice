package com.rc.wrapper;

public class WrapperEx3 {
  public static void main(String[] args) {
	int a=1;
	Integer b=a;  //autoboxing
	int c=b;     //autounboxing
	
	Integer x=1;
	Integer y=2;
	
	System.out.println(x+y);
	
	System.out.println(Integer.max(x, y));
	
	System.out.println(Integer.toBinaryString(10));
	
	System.out.println(Integer.min(x, y));
	
	String s="123";
	int i= Integer.valueOf(s);
	int j=Integer.parseInt(s);
	System.out.println(s.getClass());
	System.out.println(i);
	System.out.println(j);
}
}
