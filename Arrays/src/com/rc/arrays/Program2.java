package com.rc.arrays;

import java.util.Scanner;

public class Program2 {
     public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the no of subject: ");
		int noOfSub=sc.nextInt();
		double d[]=new double[noOfSub];
		System.out.println("Enter the marks: ");
		for(int i=0;i<d.length;i++) {
			d[i]=sc.nextDouble();
		}
		System.out.println("The marks entered are: ");
		for(double d1: d) {
			System.out.print(d1+" ");
		}
	}
}
