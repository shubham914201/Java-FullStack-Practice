package com.shubham.practice.NumberProgram;

public class QueFive {
    public static void main(String[] args) {
        
        for(int i=1;i<=100;i++){
            int cnt=0;
            if(i==1)continue;
            for(int j=2;j<=i/2;j++){
                if(i%j==0){
                    cnt++;
                }
            }
            if(cnt==0){
                System.out.print(i+" ");
            }
        }
    }
}
