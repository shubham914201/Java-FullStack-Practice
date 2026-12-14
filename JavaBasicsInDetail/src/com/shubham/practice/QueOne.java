package com.shubham.practice;

public class QueOne {

    public static void main(String[] args) {
        
    
        int n=1141131111;
        int rem=0; int cnt=0;
        while(n>0){
               rem=n%10;
               n=n/10;

               if(rem==1){
                cnt++;
               }
        }

        System.out.println(cnt);
}
}
