package com.rc.wrapperclassexample;

public class ExampleTwo {
    public static void main(String[] args) {
		
    	// int-> Integer --> Autoboxing
    	
    	int x=25;
    	Integer y;
    	y=x;   //  implicity - compiler
    	
    	System.out.println(x);
    	System.out.println(y);

    //---------------------------------------------
    	// double -> Double    //Boxing
    	
    	double m=2.5;
    	Double n;
    	n=Double.valueOf(m);
    	System.out.println(n);
    	System.out.println(m);
    	System.out.println(n.toString());
    }
}
