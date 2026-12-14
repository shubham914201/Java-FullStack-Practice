package com.shubham.basics.LambdaMaster;

public class Main3 {
    public static void main(String[] args) {
        MyInter2 i=new MyInter2() {
           @Override
           public void sayHello(){
                System.out.println("this is my first annonymous class");
            }
        };

        i.sayHello();
    }
}
