package com.shubham.practice;

public class QueSix {
    public static void main(String[] args) {
        int i=7; int cnt=0;
        int n1=0;
        int n2=1;
        System.out.print(n1+" "+n2);
        while(i>0){
            
            int n3=n1+n2;
            System.out.print(" "+n3);
            n1=n2;
            n2=n3;
            i--;
        }
    }
}
