package com.shubham.practice;

public class QueThirteen {
    static int n=1234, rev=0;  //4321
    public static void main(String[] args) {
        while(n>0){
        int rem=n%10;
        rev=rev*10+rem;
        n=n/10;
    } 
    System.out.println("rev: "+rev);
    }
   
}