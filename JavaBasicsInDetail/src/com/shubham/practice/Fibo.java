package com.shubham.practice;

import java.util.Scanner;

public class Fibo {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();

        int p=0; int i=1; int nxt=0; int cnt=2;

         System.out.print(p+" "+i);
while(cnt<=n){
          nxt=p+i;
           p=i; i=nxt;
        System.out.print(" "+nxt);
        cnt++;
}
    } 
}
