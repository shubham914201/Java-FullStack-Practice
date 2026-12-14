package com.shubham.basics.Functions.LoopScope;

public class LoopScope {
    public static void main(String[] args) {
         for(int i=0;i<10;i++){
            System.out.println(i);   // scope of 'i' is in only this block 
            int num=90;
        }

        // System.out.println(i);  not possible because i is defined in for() loop block only
    }
}
