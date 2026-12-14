package com.rc.arrays;

import java.util.Arrays;

public class QueTwo {
   public static void main(String[] args) {
	double mark[]=giveArray();
	     
	for(double marks:mark) {
		System.out.print(marks+" ");
	}
	System.out.println();
	System.out.println(Arrays.toString(giveArray()));
}
    public static double[] giveArray() {
    	double[] mark= {10.0,20.0,30.0,40.0,50.0};
    	
    	return mark;
    }
}
