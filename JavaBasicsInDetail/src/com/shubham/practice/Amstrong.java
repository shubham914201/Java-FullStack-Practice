package com.shubham.practice;

public class Amstrong {
    public static void main(String[] args) {
        int n=153;
         System.out.println(isAmstrong(n));
        // String str=String.valueOf(n);
        // String str1=Integer.toString(n);
        // int l=str.length(); int sum1=0;
        // for(int i=0;i<l;i++){
        //     int x=str.charAt(i);
        //     sum1+=x*x*x;
        //      System.out.println("sum1"+sum1);
        // }
        // System.out.println("sum1"+sum1);
        // if(sum1==n){
        //     System.out.println(n+" amstrong number");
        // }else{
        //     System.out.println(n+" is not an amstrong number");
        // }
        int num=1000;
        for(int i=0;i<num;i++){
           if(isAmstrong(i)){
             System.out.print(i+" ");
           }
        }
        
    }
    public static boolean isAmstrong(int n){
        int n1=n, n2=n; int cnt=0;int sum=0;

        while(n>0){
            n=n/10;
            cnt++;
        }
        while(n1>0){
            int rem=n1%10;
            sum+=Math.pow(rem,cnt);
            n1/=10;
        }
        if(n2!=sum){
            // System.out.println(n2+" is an amstrong number");
            return false;
         }  //else{
        //     System.out.println(n2+" is not an amstrong number");
        //     return false;
        // }
        return true;
    }
}
