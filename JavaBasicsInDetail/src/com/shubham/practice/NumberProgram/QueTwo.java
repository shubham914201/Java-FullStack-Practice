package com.shubham.practice.NumberProgram;

public class QueTwo {
    public static void main(String[] args) {
          int n=6;
          int s=0;
          for(int i=2;i<=n/2;i++){
               if(n%i==0){
                s+=i;
               }
          }
          if(s==n){
            System.out.println(n+ " is a perfect no");
          }
    }
}
