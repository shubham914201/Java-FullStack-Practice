package com.shubham.practice;

public class QueTwentyFour {
    public static void main(String[] args) {
        int n=625; boolean ans=false;
        for(int i=1;i<=n/2;i++){
          if(i*i==n){
            ans=true;
          }
        }
        System.out.println(ans);
    }
}
