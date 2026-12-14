package com.rc.arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrLstEx03 {
      public static void main(String[] args) {
		ArrayList<String> a1=new ArrayList<>();
		     a1.add("OS");
		     a1.add("Networking");
		     a1.add("DBMS");
		     a1.add("JAVA");
		     a1.add("Python");
		     
		     for(String i:a1) {
		    	 System.out.print(i+" ");
		     }
		     System.out.println();
		     
		     									
		   Iterator<String> i=  a1.iterator();
		   
		   while(i.hasNext()) {
			   System.out.print(i.next()+" ");
		   }
		   System.out.println();
		   
		   
//		   ----------------------------------------------
		   ListIterator< String> itr=a1.listIterator();
		   
		   while(itr.hasNext()) {
			   System.out.print(itr.next()+" ");
		   }
		   System.out.println();
		   while(itr.hasPrevious()) {
			   System.out.print(itr.previous()+" ");
		   }
		   
		   System.out.println();
		   while(itr.hasNext()) {
			   System.out.print(itr.next()+" ");
		   }
		   
	}
}
