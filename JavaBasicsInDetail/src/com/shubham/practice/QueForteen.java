package com.shubham.practice;

public class QueForteen {

    public static boolean isAutomorphic(long n){

        long n1=n;
        long sqrNo=n*n;
        while(n>0){
          long rem=n%10;
          long rem1=sqrNo%10;
          if(rem!=rem1){
            return false;
          }
           
          n=n/10;
          sqrNo=sqrNo/10;
        }
        
        return true;
    }
    public static void main(String[] args) {
        long n=890625; 
          System.out.println(isAutomorphic(n));
    }
}
