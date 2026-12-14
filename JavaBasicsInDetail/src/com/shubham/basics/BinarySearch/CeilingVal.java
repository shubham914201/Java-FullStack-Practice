package com.shubham.basics.BinarySearch;

public class CeilingVal {
    public static void main(String[] args) {
        int arr[]={2,3,5,8,9,10};
        int num=10;
        System.out.println(CeilingValOfNum(arr,num));
    }

    public static int CeilingValOfNum(int arr[], int num){
               int start=0; int end=arr.length-1;
                 int s=0;
               while(start<=end){
                   int mid=start+(end-start)/2;

                   if(num>arr[mid]){
                    start=mid+1;
                   }else if(num<arr[mid]){
                    end=mid-1;
                   }else{
                    return arr[mid];
                   }
               }
               return arr[start];
    }

}
