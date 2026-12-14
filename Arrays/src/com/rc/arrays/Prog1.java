package com.rc.arrays;

import java.util.Scanner;

public class Prog1 {
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
//	   int [][]a= {{1,2,3,},{4,5,6}, {7,8,9}};
	
	  /*    for(int i=0;i<a.length;i++) {
	    	  for(int j=0;j<a[0].length;j++) {
	    		  System.out.print(a[i][j]+" ");
	    	  }
	    	  
	    	  System.out.println();
	      } */
	      int r=3,c=3;
	      int [][]b=new int[r][c];
	      for(int i=0;i<b.length;i++) {
	    	  for(int j=0;j<b[0].length;j++) {
	    		  b[i][j]=sc.nextInt();
	    	  }
	      }
	      
	      for(int i=0;i<b.length;i++) {
	    	  for(int j=0;j<b[0].length;j++) {
	    		  System.out.print(b[i][j]+" ");
	    	  }
	    	  
	    	  System.out.println();
	      }
	      
	      /*
               int [][]e=new int[3][];
	      
	       System.out.println(e[0][0]);
	       */
}
}
