package com.rc.arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrlstEx01 {
public static void main(String[] args) {
	ArrayList<Integer> ls=new ArrayList<Integer>();
	
	ls.add(10);
	ls.add(20);
	ls.add(30);
	ls.add(40);
	ls.add(50);
	ls.add(60);
	
//	try {
//	System.out.println(ls.get(ls.size()+1));
//	}catch(Exception e) {
//		e.printStackTrace();
//	}
	
	
	
	Iterator itr=ls.iterator();
	
//	itr.hasNext();
//	System.out.print(itr.next()+" ");
//	itr.hasNext();
//	System.out.print(itr.next()+" ");
//	itr.hasNext();
//	System.out.print(itr.next()+" ");
//	itr.hasNext();
//	System.out.print(itr.next()+" ");
//	itr.hasNext();
//	System.out.print(itr.next()+" ");
//	itr.hasNext();
//	System.out.print(itr.next()+" ");
	
	/*
	while(itr.hasNext()) {
		System.out.print(itr.next()+" ");
	}  */
	
/*	while(itr.hasNext()) {
		System.out.print(itr.next()+" ");
	}
	*/   // cursor moved to the lst so will not get any op here
	
//	while(itr.hasNext()) {
//		System.out.print(itr.next()+" ");
//		System.out.print(itr.next()+" ");
//	}
	
	for(Integer o: ls) {
		System.out.print(o);
	}
	System.out.println();
	for(Integer o: ls) {
		System.out.print(o);
	}
}
}
