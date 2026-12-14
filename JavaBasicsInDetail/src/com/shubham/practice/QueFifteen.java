package com.shubham.practice;

public class QueFifteen {

    public static int fact(int n){
        
        if(n==0){
            return 1;
        }
        return n*fact(n-1);
    }
    public static void main(String[] args) {
        int n=255555,n1=n;int sum=0;
         
        while(n>0){
            int r=n%10;
            sum+=fact(r);
            n=n/10;
        }
        if(sum==n1){
            System.out.println(n1+" is a peterson no");
        }else{
            System.out.println(n1+" is not a peterson no");
        }    
    }
}
