package com.shubham.practice;

public class Fibo01 {
    public static void main(String[] args) {
        //0 1 1 2 3 5 8 13 21 34
       int n=7; 
       int n1=0;
       int n2=1;
       System.out.print(n1+" "+n2+" ");
       while(n-2>0){
       int n3=n1+n2;
       System.out.print(n3+" ");
       n1=n2; n2=n3;
       n--;


       }

    }
}
