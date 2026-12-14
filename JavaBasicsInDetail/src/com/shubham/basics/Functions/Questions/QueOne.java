package com.shubham.basics.Functions.Questions;

import java.util.Scanner;

public class QueOne {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        isPrime(n);
    }

public static void isPrime(int n){
        int i=2; int cnt=0;
    while(i<=n){
        if(n%i==0){
           cnt++;
        }
        i++;
    }
    if(cnt==1){
        System.out.println(n+" is prime");
    }
    else{
        System.out.println(n+ " is not prime");
    }
} 
  
}
