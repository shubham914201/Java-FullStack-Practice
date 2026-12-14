package com.rc.wrapperclassexample;

public class ExampleOne {
  public static void main(String[] args) {
	  char []ch= {'a','b','c'}; 
	System.out.println(10);
	System.out.println(10.0);
	System.out.println(new ExampleOne());
	System.out.println(new String());
	System.out.println(new double[5]);
	System.out.println(new char[5]);
	
	System.out.println(ch);
	
	int x=100;
	Integer y;
	Integer z;
	
	y=x;
	z=Integer.valueOf(x);
	
	System.out.println(x);
	System.out.println(y.toString());
	System.out.println(z.toString());
}
}
