package com.shubham.basics.BinarySearch.BSQs;

public class QueThree {
    public static void main(String[] args) {
        int arr[]={1,7,7,7,7,9,11};
        int target=7;

        binarySearch(arr, target);
    }

    public static void binarySearch(int arr[], int target){
        int s=0; int e=arr.length-1; int a=0,b=0; int cnt=0, cnt1=0;
       
        while(s<=e){
            if(arr[s]!=target){
                s++;
            } if(arr[s]==target && cnt<1){
                a=arr[s];
                cnt++;
            } if(arr[e]!=target){
                  e--;
            } if(arr[e]==target && cnt1<1){
                b=arr[e];
            }

        }
        System.out.println(a+" "+b);
    }
}
