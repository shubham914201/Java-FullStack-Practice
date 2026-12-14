package com.shubham.practice.ArrayQues;

public class QueEight {
    public static void main(String[] args) {
        //sort in descending order
        int arr[]={1,5,7,6,3,2};

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
               if(arr[i]<arr[j]){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
               }
            }
        }
        for(int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
