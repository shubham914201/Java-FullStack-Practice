package com.shubham.basics.LambdaMaster;

public class Main4 {
    public static void main(String[] args) {
        MyInter3 i=()->{
            System.out.println("first time using lambda expression");
        };

        MyInter3 i2=()-> System.out.println("2nd time using lambda");
        i.sayHello();
        i2.sayHello();
    }
}
