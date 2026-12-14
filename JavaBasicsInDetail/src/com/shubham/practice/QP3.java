package com.shubham.practice;

public class QP3 {
       public static void main(String[] args) {
        int n=123; int n1=n;
         int s=0;
         int p=1;

         while(n>0){
            int d=n%10;
            s=s+d;
            p=p*d;
            n=n/10;
         }

         if(s==p){
            System.out.println(n1+" spy no");
         }else{
            System.out.println(n1+" is not a spy no");
         }

       }
}
