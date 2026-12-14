package com.shubham.practice;

public class QueSeventeen {
    //prog to print nth fibo series
    public static void main(String[] args) {
        int n=0,n1=1,n2=0;
        int x=7,x1=2;
        if(x==1){
        System.out.println(n+" ");
        }
        if(x==2){
            System.out.println(n1+" ");
        }
        while(x1<x){
        n2=n+n1;
        n=n1;
        n1=n2;
        x1++;
        if(x1==x){
        System.out.println(n2);
        }
        }
        // if(x1==x){
        // System.out.println(n2);
        // }

    }
}
