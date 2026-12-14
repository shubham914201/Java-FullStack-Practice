package com.rc.collectionfw;

import java.util.ArrayList;

public class ArrlistExOne {
   public static void main(String[] args) {
	ArrayList al=new ArrayList();
	
	al.add(10);
	al.add(10.5);
	al.add("abc");
	al.add('a');
	al.add(true);
	al.add(null);
	
	System.out.println(al);
	al.add(1,"xyz");
	
	System.out.println(al);
}
}
