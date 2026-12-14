package com.shubham.practice.NumberProgram;

public class Q1 {
    public static void main(String[] args) {
        int n=5;
    for(int i=1;i<=n;i++){
        int cnt=0;
        for(int j=1;j<=n+1-i;j++){  // 65 66 67  65 67 69   
          if(j%2==0){
            System.out.print("*");
          }else{
            cnt++;
            System.out.print((char)(cnt+64));
          }
        }
        System.out.println();
    }
}
}
