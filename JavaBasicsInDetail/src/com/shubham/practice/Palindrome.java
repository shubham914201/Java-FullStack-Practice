package com.shubham.practice;

public class Palindrome {
    public static void main(String[] args) {
        int n=125; int n1=n; int rev=0; 
        while(n>0){
           int rem=n%10;
           rev=rev*10+rem;
           n=n/10;  
        }
        if(n1==rev){
            System.out.println(n1+" is a palindrome no");
        }else{
            System.out.println(n1+" is not a palindrome no");
        }
    }
}
