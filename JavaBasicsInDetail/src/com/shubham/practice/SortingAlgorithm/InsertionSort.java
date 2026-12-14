package com.shubham.practice.SortingAlgorithm;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[]={1};

        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
        public static void insertionSort(int arr[]){
            for(int i=0;i<arr.length-1;i++){
                for(int j=i+1;j>0;j--){
                    if(arr[j]<arr[j-1]){
                        swap(arr,j,j-1);
                    }else{
                         break;
                    }
                }
            }
        }

        public static void swap(int arr[],int s,int e){
            int t=arr[s];
            arr[s]=arr[e];
            arr[e]=t;
        } 
}
