package com.shubham.practice.SortingAlgorithm;

import java.util.Arrays;

public class SelectionSortAltMethod {
  public static void main(String[] args) {
    int arr[]={1,2,-31,4,0 };
        selectionSortAltMth(arr);
        System.out.println("sorted arr: "+Arrays.toString(arr));
        
  }

     public static void selectionSortAltMth(int arr[]){
                for(int i=0;i<arr.length;i++){
                    int last=arr.length-1-i;
                    int maxIdx=getMaxIdx(arr,0,last);
                    swap(arr,last,maxIdx);
                }
  }
        public static int getMaxIdx(int arr[],int s,int e){
            int max=s;
                    for(int j=s;j<=e;j++){
                        if(arr[max]<arr[j]){
                              max=j;
                        }
                    }
                    return max;
        }

        public static void swap(int arr[],int lst, int lstIdx){
            int temp=arr[lst];
            arr[lst]=arr[lstIdx];
            arr[lstIdx]=temp;
        }
    
}