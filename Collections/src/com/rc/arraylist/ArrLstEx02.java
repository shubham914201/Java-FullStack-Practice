package com.rc.arraylist;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrLstEx02 {
	
	public static void main(String[] args) {
		ArrayList<Integer> ls=new ArrayList<Integer>();
		
		ls.add(10);
		ls.add(20);
		ls.add(30);
		ls.add(40);
		ls.add(50);
		ls.add(60);
		
		Iterator<Integer> i=ls.iterator();
		Integer r=i.next();
		
		System.out.println(r);
	}
}
