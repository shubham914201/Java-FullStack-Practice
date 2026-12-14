package com.shubham.practice;

public class QueTwo {
        public static void main(String[] args) {

            int rem1=0; int n= 875619; int rev=0;
             while(n>0){
               rem1=n%10;
               rev=rev*10 +rem1;
               n=n/10;
               
        }

        System.out.println("rev"+rev);

        }
}
