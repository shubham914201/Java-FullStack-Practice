package com.shubham.practice.ArrayQues;

import java.util.Arrays;

public class QueSix {
    public static int[] k_Rotate_Right(int arr[], int k){
        int n=arr.length;
        reverse(arr,0,n-1);
        reverse(arr,0,k-1 );
        reverse(arr,k,n-1);
        

        return arr;

    }
    public static void reverse(int arr[],int start,int end){
         while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
         }
    }
    public static void main(String[] args) {
        // k-rotate left
        int arr[]={1,2,3,4,5}; int k=2;
       System.out.println(Arrays.toString(k_Rotate_Right(arr,k)));
    }
}
