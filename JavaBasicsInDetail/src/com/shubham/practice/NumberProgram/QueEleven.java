package com.shubham.practice.NumberProgram;
import java.util.Scanner;
public class QueEleven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(decimalToOct(n));
    }
    public static String decimalToOct(int n){
         String oct="";
         while(n>0){
            int d=n%8;   
            oct=d+oct; 
            n=n/8;
         }
         return oct;
    } 
}
