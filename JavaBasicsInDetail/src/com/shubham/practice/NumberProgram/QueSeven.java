package com.shubham.practice.NumberProgram;

public class QueSeven {
    public static void main(String[] args) {
        int n=30; boolean rst=false;int nthroot=0;

        for(int i=1;i<n/2;i++){
            int res=1; int root=3; 
            while(root>0){
               res*=i;
               root--;
            }
            if(res==n){
                rst=true;
                nthroot=i;
                break;
            }
        }
        if(rst){
            System.out.println(nthroot+" is the nth root of "+n);
        }else{
            System.out.println("there is no nth root of "+n);
        }
    }
}
