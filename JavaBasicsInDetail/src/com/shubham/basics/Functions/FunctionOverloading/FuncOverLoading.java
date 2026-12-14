package com.shubham.basics.Functions.FunctionOverloading;

import java.util.Arrays;

public class FuncOverLoading {
    public static void main(String[] args) {
       /*  fun(20);
        fun("Shub"); */
    /*     System.out.println(sum(20, 30, 20)); */

    // demo(1,2,3,4,5);
    // demo("shub", "aman", "ram" );
    // demo();
    }

    static void demo(int ...v){
     System.out.println(Arrays.toString(v));
    }
    static void demo(String ...v){
     System.out.println(Arrays.toString(v));
    }
    static int sum(int a, int b){
       return a+b;
    }
     static int sum(int a, int b, int c){
       return a+b+c;
    }
    static void fun(int a){
     System.out.println(a);
    }
    static void fun(String name ){
    System.out.println(name);
    }
}
