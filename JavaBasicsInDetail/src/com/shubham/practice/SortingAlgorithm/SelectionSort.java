package com.shubham.practice.SortingAlgorithm;

public class SelectionSort {
    public static void main(String[] args) {
        int arr[]={1,2,-31,4,0 };
        selectionSort(arr);
        System.out.println("sorted arr: ");
        printArray(arr);
    }

    public static void selectionSort(int arr[]){
             for(int i=0;i<arr.length;i++){
                int min_idx=i;
                for(int j=i+1;j<arr.length;j++){
                    if(arr[j]<arr[min_idx]){
                        min_idx=j;
                    }
                }
                int temp=arr[i];
                arr[i]=arr[min_idx];
                arr[min_idx]=temp;
             }
    }

    public static void printArray(int arr[]){
             for(int val:arr){
                System.out.print(val);
             }
    }
}
// tc is O(n^2) & sc is O(1)
// swap idex 0 ele with the mim value of arr, then swap 2nd idx value with the idx with 2nd min value in the arr