package com.shubham.practice;

public class QueEighteen {
    //prog to print alternate prime nos
    public static void main(String[] args) {
         int c=0,x=7;
        for(int i=2;i<=50;i++){
            int cnt=0;
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                     cnt++;
                }
            }
            if(cnt==0){
              //  System.out.print(i+" "); //lst of prime 
                c++;

                if(c==x){
                 //   System.out.print(i+" "); //nth prime
                }

                if(c%2!=0){
                 System.out.print(i+" ");
                }
            }
        }
    }
}
