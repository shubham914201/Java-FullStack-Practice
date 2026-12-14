package com.shubham.practice.NumberProgram;
import java.util.*;
public class QueTweleve{
      public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n=sc.nextInt(); 
        System.out.println("Enter a base: ");
        int base=sc.nextInt();
        System.out.println(decimalToHex(n,base));

      }

      static String decimalToHex(int num, int base){
            String rs="";
            String str="0123456789ABCDEF";
            while(num>0){
                 int d=num%base;
                 char ch=str.charAt(d);
                 rs=ch+rs;
                 num=num/base;
            }
            return rs;
      }  
}