package com.shubham.practice.SortingAlgorithm;

import java.util.Arrays;

public class CyclicSrtAltMth {
    public static void main(String[] args) {
        int arr[]={5,1,3,4,2  };  
        cyclicSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void cyclicSort(int arr[]){
              int i=0;

              while(i<arr.length){
                int correct=arr[i]-1;
                if(arr[i]!=arr[correct]){
                    swap(arr,i,correct);
                }else{
                    i++;
                }
              }
    }
    public static void swap(int arr[],int s, int e){
        int t=arr[s];
        arr[s]=arr[e];
        arr[e]=t;
    }  
}
