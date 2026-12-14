package com.rc.practice;

public class QueTwo {
     int a=10;
     String brand;
     public static void main(String[] args) {
		QueTwo q=new QueTwo();  String b;
		QueTwo q1=new QueTwo();
		QueTwo q2=new QueTwo();
		QueTwo q3=null;
		q.test();
//		test();
		q.brand="apsara";
		q1.brand="doms";
	    q=q2;
	    q1=q;
		System.out.println(q.brand);
		System.out.println(q1.brand);
		
		try {
		System.out.println(q3.brand);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
     
     public void test() {
    	 int a=20;
    	 System.out.println(a);
    	 System.out.println(this.a);
     }
}
