package com.rc.arrays;

import java.util.Scanner;    // 10, 20, 30, 40  // 15 25 35 45

public class QueThree {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the size: ");
	int size=sc.nextInt();
	
	double mark[]=new double[size];
	double res[]=printmark(mark);
	System.out.print("marks: ");
	for(int i=0;i<mark.length;i++) {
		System.out.print(res[i]+" ");
	}
}
  
  public static double[] printmark(double mark[]) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter the ele: ");
	  for(int i=0;i<mark.length;i++) {
		  mark[i]=sc.nextDouble()+5.0;
	  }
	  
	  return mark;
  }
}
