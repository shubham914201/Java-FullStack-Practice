package com.shubham.practice.NumberProgram;

public class QueFour {
    public static void main(String[] args) {
        int n=8; int cnt=0;
        for(int i=2;i<=n/2;i++){
             if(n%i==0){
                cnt++;
             }
        }
        if(cnt==0){
            System.out.println(n+" is prime");
        }else{
            System.out.println(n+" is  not a prime");
        }
    }
}
