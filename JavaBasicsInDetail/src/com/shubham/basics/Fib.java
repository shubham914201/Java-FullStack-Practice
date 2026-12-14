package com.shubham.basics;

public class Fib {

      public static void main(String[] args) {
        int a=0; int b=1; int n=9;
        n=n-2;
         int a1=0;

         System.out.print(a+" "+b+" ");

         while(n>=1){
         a1=a;
         a=b;
         b=a1+b;

         System.out.print(b+" ");
            n--;
         }

      }   
}
