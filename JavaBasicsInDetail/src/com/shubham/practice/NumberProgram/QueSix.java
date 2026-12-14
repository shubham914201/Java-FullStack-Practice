package com.shubham.practice.NumberProgram;

import java.util.Scanner;

public class QueSix{

    public static boolean isPrime(int n){
            if(n<2){
                return false;
            }
            for(int i=2;i<Math.sqrt(n);i++){
                if(n%i==0){
                    return false;
                }
            }
            return true;
    }

    public static boolean isPalindrome(int n){
              int originalNo=n; int rev=0;
              while(n>0){
                int r=n%10;
                rev=rev*10+r;
                n/=10;
              }

              return originalNo==rev;
    } 
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=sc.nextInt();
    if(isPrime(n)&&isPalindrome(n)){
          System.out.println(n+" is a prime Palindrome");
    }else{
        System.out.println(n+" is not a prime Palindrome");
    }
    System.out.println(isPrime(n)&&isPalindrome(n));
}
}