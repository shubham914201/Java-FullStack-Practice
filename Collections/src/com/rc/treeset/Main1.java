package com.rc.treeset;

import java.util.Iterator;
import java.util.TreeSet;

public class Main1 {
      public static void main(String[] args) {
	      TreeSet<Laptop> t=new TreeSet<Laptop>();
	      
	      t.add(new Laptop("HP", 101, 8));
	      t.add(new Laptop("Lenovo", 102, 16));
	      t.add(new Laptop("HP", 103, 16));
	      
	      
	      Iterator i=t.iterator();
	      
	      while(i.hasNext()) {
	    	  System.out.println(i.next());
	      }
	      
	}
}
