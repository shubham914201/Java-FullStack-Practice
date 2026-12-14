package com.shubham.practice;

public class QueTwentyThree {
    public static void main(String[] args) {
         int a=100,b=400,c=2000;
        int res= a>b? (a>c ? a:c ) :(b>c? b:c);
        System.out.println(res);
    }
}
