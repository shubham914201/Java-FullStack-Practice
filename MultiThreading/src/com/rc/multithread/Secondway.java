package com.rc.multithread;


class demo implements Runnable{
	
	@Override
	public void run() {
		System.out.println("executed thread");
	}
}

public class Secondway {
	 public static void main(String[] args) {
		 demo d=new demo();
		 Thread t=new Thread(d);
			
			t.start(); 
			
		}
	}
