package com.rc.arraylist;

import java.util.ArrayList;

public class ArrLstEx04 {
    public static void main(String[] args) {
		ArrayList a1=new ArrayList();
		
		a1.add(10);
		
		ArrayList a2=new ArrayList();
		 a2.add(20);
		 a2.add(30);
		 a2.add(40);
		 a2.add(50);
		 
		 a1.add(a2);
		 
		 System.out.println(a1);
		 
		 System.out.println((((ArrayList<Integer>) a1.get(1)).get(0)));
	}
}
