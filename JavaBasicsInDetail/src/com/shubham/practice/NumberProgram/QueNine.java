package com.shubham.practice.NumberProgram;

public class QueNine {
    public static void main(String[] args) {
        int n=18, originalNo=n;
         int s=0;
        while(n>0){
             s+=n%10;
             n/=10;
        }
        // System.out.println(s);
        if(originalNo%s==0){
            System.out.println(originalNo+" is a harsad no");
        }else{
            System.out.println(originalNo+" is not a harsad no");
        }
    }
}
