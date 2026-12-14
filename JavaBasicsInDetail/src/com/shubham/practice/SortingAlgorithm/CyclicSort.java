package com.shubham.practice.SortingAlgorithm;

import java.util.Arrays;

public class CyclicSort {
    public static void main(String[] args) {
        int arr[]={2,4,5,1,3};  //25314  52314  42315 12345
        cyclicSrt(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void cyclicSrt(int arr[]){
      
       for(int i=0;i<arr.length;i++){
        int correctidx=arr[i]-1;
        if(arr[i]!=arr[correctidx]){
           swap(arr,i,correctidx);
        }
       }
    }

    public static void swap(int arr[],int s,int e){
        int t=arr[s];
        arr[s]=arr[e];
        arr[e]=t;
    }
}
