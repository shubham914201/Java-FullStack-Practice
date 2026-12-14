package com.rc.arrays;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   Employee e[]=new Employee[3];
	   
	   
	   for(int i=0;i<e.length;i++) {
	     
	      String name=sc.nextLine();
	      double sal=sc.nextDouble();
	      int age=sc.nextInt();
	      
	     sc.nextLine();
	      
	      e[i]=new Employee(name, sal,age);
	      
	      
	   }
	   
	   for(int i=0;i<e.length;i++) {
		 e[i].getDet();
	   }
	   
	  
}
}
