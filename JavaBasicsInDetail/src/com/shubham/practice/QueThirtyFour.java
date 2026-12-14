package com.shubham.practice;

public class QueThirtyFour {
    public static void main(String[] args) {
        int a=10,b=5,c=30;
        int res=a>b ? (a>c ? a:c) : (b>c ? b:c);
        
        System.out.println(res);
    }
}
