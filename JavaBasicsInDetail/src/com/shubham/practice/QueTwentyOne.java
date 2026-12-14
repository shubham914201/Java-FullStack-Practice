package com.shubham.practice;
import java.lang.Math;
public class QueTwentyOne {
    public static void main(String[] args) {
        int n1=8,n2=268;
        int min=Math.min(n1,n2);
        int max=Math.max(n1,n2);
        
        int rem=-1; 
        while(rem!=0){
            rem=max%min;
            max=min;
            min=rem;
        }
        System.out.println(max+" is the gcd of "+n1+" & "+n2);
    }
    }
