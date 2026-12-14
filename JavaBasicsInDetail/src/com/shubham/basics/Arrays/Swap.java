package com.shubham.basics.Arrays;

import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
       // swap(arr,2,3);
       reverse(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void reverse(int arr[]){
        int start=0; int end=arr.length-1;
        
        while(start<end){ 
        swap(arr,start, end);
        start++;
        end--;
        }
    }
    public static void swap(int arr[],int inx1, int inx2){
        int temp=arr[inx1];
        arr[ inx1]=arr[inx2];
        arr[ inx2]=temp;
    }
}
