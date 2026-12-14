package com.shubham.practice;

import java.util.Scanner;

public class PrimePalindrome {


    public static int prime(int n){
          
        int cnt=0;
        for(int i=2;i<n/2;i++){
            if(n%i==0){
                 cnt++;
            }
        }

        if(cnt==0){
            return n;
        }
        return -1;
    }

    public static boolean palindrome(int p){
          int rev=0;   int p1=p;    
        while(p>0){
            int r=p%10;
            rev=rev*10+r;
            p=p/10;
        }
        return rev==p1;
    }
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
          int p= prime(n);
         System.out.println(palindrome(p));
    }
}
