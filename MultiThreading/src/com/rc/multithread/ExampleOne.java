package com.rc.multithread;

class Email extends Thread{
	@Override
	public void run() {
		
		System.out.println("email thread executed");
	}
}

class Text extends Thread{
	@Override
	public void run() {
		
		System.out.println("text thread executed");
	}
}
public class ExampleOne {
      public static void main(String[] args) {
		Email e=new Email();
		e.start();
		
		Text t=new Text();
		t.start();
	}
}
