package com.shubham.practice;

public class QueSixteen {
    public static void main(String[] args) {
        int c=0; int n=6;int i=2; int cnt=0;

        while(c!=n){
        if(n==1){
            System.out.println("2");
            break;
        }
        for(int j=2;j<i;j++){
        if(i%j==0){
            cnt++;
        }
        }
        if(cnt==0){
        c++;
        System.out.println("c"+c);
        }
        i++;
    }

    System.out.println(i);
}
}
