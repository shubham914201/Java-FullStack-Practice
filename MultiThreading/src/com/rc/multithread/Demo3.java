package com.rc.multithread;

//isAlive() method use in Thread
class Payment3 extends Thread{
	public void run() {
		System.out.println("payment processing");
		System.out.println(Thread.currentThread().getName()+" "+Thread.currentThread().getPriority());
		try {
			Thread.sleep(4000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class Demo3 {
	public static void main(String[] args) throws InterruptedException{
		Payment3 p1=new Payment3(); 
		Payment3 p2=new Payment3();
		 
		 
			p1.setPriority(2);
			p2.setPriority(8);
//		 System.out.println(p2.isAlive());
			p1.start();
			p1.join();
		    p2.start();
//		System.out.println(p2.isAlive());
//		p2.join();
//		System.out.println("main thread has to wait");
		
	
		}
}
