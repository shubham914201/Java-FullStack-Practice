package com.rc.multithread;

// join() method for synchronization - means 2nd thread will wait until the first
// one get  executing.

class Payment extends Thread{
	public void run()
	{
		System.out.println("payment is processing");
		for(int i=0;i<3;i++) {
			System.out.println(i);
		}
	}
}
public class ThreadMethod {
     public static void main(String[] args) throws InterruptedException{
		Payment p1=new Payment();
		Payment p2=new Payment();
		p1.start();
		p1.join();
		p2.start();
	}
}
