package com.rc.practice;

public class Mobile {
	String brand;
   public static void main(String[] args) {
	Mobile m=new Mobile(); 
	m.brand="vivo";
	m.display(m);
	System.out.println(m.brand);
   }
   
   public void display(Mobile m) {
	   Mobile m1=new Mobile();
	   m1.brand="cello";
//	   m=m1;
//	   m.brand="c";
	   
	   System.out.println(m.brand);
	   System.out.println(m1.brand);
   }
}
