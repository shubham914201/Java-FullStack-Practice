package com.rc.multithread;
class Payment1 extends Thread{
	public void run() {
		System.out.println("payment processing");
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}
public class Demo1 {
     public static void main(String[] args) throws InterruptedException{
    	 Payment1 p1=new Payment1();
    	 Payment1 p2=new Payment1();
    	 
    	p1.start();
    	p1.join();
    	System.out.println("main thread has to wait");
	}
}
