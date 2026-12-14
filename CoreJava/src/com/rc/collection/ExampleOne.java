package com.rc.collection;

import java.util.Scanner;

public class ExampleOne extends Object{
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  
	ExampleOne ex[]=new ExampleOne[5];
	
		Object a=10,b="shub",c=94.0,d='A',e=true;
		try {
		ex[0]= (ExampleOne)a;
		ex[1]= (ExampleOne)b;
		ex[2]= (ExampleOne)c;
		ex[3]= (ExampleOne)d;
		ex[4]= (ExampleOne)e;
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		
	
		for(ExampleOne ex1: ex) {
			try {
			System.out.print(ex1+" ");
			}catch(Exception e1) {
				e1.printStackTrace();
			}
		}

	  Object o[]= {10, "shub", 94.0, 'A', true};
	
	  for(Object o1: o)
		System.out.print(o1+" ");
}
}
