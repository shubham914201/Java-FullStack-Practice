package com.shubham.basics.MultiThreading;

class UserThread extends Thread{
    @Override 
    public void run(){
          System.out.println("This is user defined thread");
    }
    
}
public class ThreadOp {
    public static void main(String[] args) {
        //Thread
        Thread t=Thread.currentThread();
        String tn=t.getName();
        System.out.println(tn);

        System.out.println("current running thread is "+tn);

        //setname
        t.setName("mythread");
        System.out.println(t.getName());

        try{
            Thread.sleep(5000);
        }catch(Exception e){
             
        }

        t.getId();

        //   userthread obj
        UserThread th=new UserThread();
        th.start();
    }
}
