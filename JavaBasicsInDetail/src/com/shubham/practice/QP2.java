package com.shubham.practice;

import java.util.Scanner;

public class QP2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n%7==0||n%10==7){
            System.out.println(n+ " is a buzz no");
        }else{
            System.out.println(n+" is not a buzz no");
        }
    }
}
