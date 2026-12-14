package com.shubham.practice;

public class QueP1 {
      public static void main(String[] args) {
        int n1=0;
        int n2=1;
        int n3=0;
        int i=1;
        int range=60;
         System.out.println(n1+"  "+n2+" ");
        while(i<range){
            n3=n1+n2;
            System.out.println(n3+" ");
            n1=n2; n2=n3;
            i++;
        }
      }
}
