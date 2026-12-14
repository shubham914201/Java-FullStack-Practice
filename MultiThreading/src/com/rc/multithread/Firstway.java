package com.rc.multithread;

class Amazon extends Thread{
	public void run() {
		System.out.println("executed thread");
	}
}
public class Firstway {
      public static void main(String[] args) {
		Amazon a=new Amazon();
		a.start();
	}
}
