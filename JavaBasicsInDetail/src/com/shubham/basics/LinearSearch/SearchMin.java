package com.shubham.basics.LinearSearch;

public class SearchMin {
     public static void main(String[] args) {
        int arr[]={18,12,-7,3,14,28};

        //int min=Integer.MAX_VALUE;
        int min=arr[0];

        for(int i=0;i<arr.length;i++){
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println(min);
     }
}
