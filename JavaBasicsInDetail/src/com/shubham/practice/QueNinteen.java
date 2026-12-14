package com.shubham.practice;

public class QueNinteen {
    public static void main(String[] args) {
        double n=2; 
        double t;
        double sqrtRoot=n/2;

        do{
            t=sqrtRoot;
            sqrtRoot=(t+n/t)/2;
        }while((t-sqrtRoot)!=0);

        System.out.println(sqrtRoot);
    }
}
