package com.shubham.practice.ArrayQues;

public class QueThree {
    public static void main(String[] args) {
        int arr[]={5,5,5,6,7,7,7,8,10};
        
        int size=arr.length;
        int arr1[]=new int[size+5];
        
        for(int i=0;i<arr.length;i++){
            int j=0; 
            while(arr[i]!=j){
                j++;
            }
            
            arr1[j]=j;
        }
        
        for(int i=0;i<arr.length;i++){
            int x=0;
         for(int j=0;j<arr1.length;j++){
            if(j==arr[i]){
                System.out.println(arr1[j]);
                x=arr[i];
            }
         }
        }
    }
}
