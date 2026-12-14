package com.rc.multithread;
// isAlive() method use in Thread
class Payment2 extends Thread{
	public void run() {
		System.out.println("payment processing");
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class Demo2 {
	public static void main(String[] args) throws InterruptedException{
   	 Payment2 p1=new Payment2();
   	 Payment2 p2=new Payment2();
   	 System.out.println(p1.isAlive());
   	p1.start();
   	System.out.println(p1.isAlive());
   	p1.join();
   	System.out.println("main thread has to wait");
	}
}
