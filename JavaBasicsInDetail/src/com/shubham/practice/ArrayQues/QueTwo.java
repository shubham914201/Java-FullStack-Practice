package com.shubham.practice.ArrayQues;

public class QueTwo {
    public static void main(String[] args) {
        int arr[]={5,5,5,6,7,7,7,8,10};
        
        int size=arr.length;
        int arr1[]=new int[size];
        
        for(int i=0;i<=arr.length;i++){
            int j=0; int cnt=0;
            if(arr[i]!=j){
                cnt=0;
            }
            
            while(arr[i]!=j){
                j++;
            }
            
            arr1[j]=j;
            if(arr[i]==j && cnt==0){
            System.out.println(arr[i]+"-->"+j);
            cnt++;
            }
        }

        // for(int i=0;i<=arr.length;i++){
        //      int j=0;
        //   while(arr[i]!=j){
        //       System.out.println(j+"-->"+arr1[j]);
        //   }
        //   j++;
        // }
    }
}
