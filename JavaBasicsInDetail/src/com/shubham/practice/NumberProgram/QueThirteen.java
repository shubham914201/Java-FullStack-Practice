package com.shubham.practice.NumberProgram;

import java.util.Scanner;

public class QueThirteen {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter hexadecimal no: ");
        String str=sc.nextLine();

        System.out.println(hexatodec(str));
    }

    static int hexatodec(String str){
           int res=0;
           int l=str.length();  //"7B"
           while(l>0){
            char ch=str.charAt(l-1); int cnt=0;
            int d=0;
            if(ch>=65&&ch<=70){
                d=ch-55;
            }else if(ch>=97&&ch<=102){
                d=ch-87;
            }else{
                d=ch-48;
            }
            res=res+d*(int)(Math.pow(16, cnt));
            l--;
            cnt++;
           }
           return res;
    }
}
