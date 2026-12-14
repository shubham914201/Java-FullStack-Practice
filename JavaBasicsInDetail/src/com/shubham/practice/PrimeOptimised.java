package com.shubham.practice;

public class PrimeOptimised {
    public static void main(String[] args) {
        int n=10; int cnt=0;

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
             cnt++;
             break;
            }
           
        }
        if(cnt>0){
        System.out.println(n+" is not prime");
        }else{
        System.out.println(n+" is prime");
        }
    }
}
// t.c -> O(sqr root(n)) -- best t.c