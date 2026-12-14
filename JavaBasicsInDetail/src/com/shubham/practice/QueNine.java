package com.shubham.practice;

public class QueNine {

    public static void main(String[] args) {
      
        int arr[]={10,12,14,15,19};

        // max(arr);
       System.out.println(max(arr));
       System.out.println(maxInRange(arr, 1,3 ));
    }
    
     public static int maxInRange(int arr[], int start, int end){
         
        int maxVal=arr[start];
        for(int i=start;i<end;i++){
            if(arr[i]>maxVal){
                maxVal=arr[i];
            }
        }

       return maxVal;

     }
    static int max(int[] arr){
        int maxVal=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>maxVal){
                maxVal=arr[i];
            }
        }

        // System.out.println(maxVal);
       return maxVal;
    }


}
