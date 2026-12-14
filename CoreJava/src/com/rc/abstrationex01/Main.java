package com.rc.abstrationex01;

public class Main {
   public static void main(String[] args) {
	Mobile m=new Mobile("iphone",200000.0,8,256);
	AC ac=new AC("Hitachi", 50000.0,16.0,"black");
	
	m.buyProduct();
	ac.buyProduct();
}
}
