package com.shubham.basics.BinarySearch;

public class OrderAgnosticBS {
    public static void main(String[] args) {
        int arr[]={-2,-4,-6,-8};
        int target=-8;
        int ans=OrderAgnosticBS(arr,target);
        System.out.println(ans);
    }

    public static int OrderAgnosticBS(int arr[], int target){
        int start=0; int end=arr.length-1;
         
         boolean isAgn=arr[start]<arr[end];
        while(start<=end){
            int mid= start+(end-start)/2;
           if(isAgn){
             if(target>arr[mid]){
                 start=mid+1;
             }
             else{
                  end=mid-1;
                 }
           }
           else{
                if(target>arr[mid]){
                 end=mid-1;
                }else{
                 start=mid+1;
                }
            }

            if(target==arr[mid]){
                 return mid;
            }
        }

        return -1;
    }
}
