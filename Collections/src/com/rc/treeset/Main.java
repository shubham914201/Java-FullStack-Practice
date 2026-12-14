package com.rc.treeset;

import java.util.Iterator;
import java.util.TreeSet;

public class Main {
     public static void main(String[] args) {
		TreeSet<Student> t=new TreeSet<Student>();
		
		t.add(new Student("deepak", 101, "vijaynagar"));
		t.add(new Student("Amit", 102, "Bangalore"));
	    t.add(new Student("Rahul", 103, "Delhi"));

	    Iterator i=t.iterator();
	    
	    while(i.hasNext()) {
	    	System.out.println(i.next());
	    }
	}
}
