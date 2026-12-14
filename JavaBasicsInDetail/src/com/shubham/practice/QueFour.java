package com.shubham.practice;

public class QueFour {
    public static void main(String[] args) {
        int a=5;
        int i=2;
        int cnt=0;
        while(i<a){ 
            if(a%i==0){
                cnt++;
            }
             i++;
        }
        if(cnt>0){
        System.out.println(" not prime");
        }else{
            System.out.println("prime");
        }
        
    }
}
