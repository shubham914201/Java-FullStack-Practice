package com.shubham.basics.Functions.Methods;

public class StringExample {
    public static void main(String[] args) {
        String s=greet();
        System.out.println(greet());
        System.out.println(sum3(20,30));

    }

    static String greet(){
        String str="How are u ?";
          return str;
    }

    static int sum3(int a, int b){
           int sum=a+b;
           return sum;
    }
}

/* 
     return_type method_name(arguments){
     
     //body

     return statement;
     }

*/
