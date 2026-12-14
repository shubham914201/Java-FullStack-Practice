package com.shubham.basics.LinearSearch;

public class LinearSearch {
    public static int LinearSearch01(int arr[], int target){
       if(arr.length==0){
        return -1;
      }
      // for(int i=0;i<arr.length;i++){
      //   if(arr[i]==target){
      //      return i;
      //   }
      // }
      // return -1;

      for(int element:arr){
        if(element==target){
          return element;
        }
      }
      return -1;
    }
        
    public static boolean LinearSearch02(int arr[], int target){
      if(arr.length==0){
        return false;
      }
      for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
           return true;
        }
      }
      return false;
    }
    public static void main(String args[]){
      int arr[]={12,14,9,10,-1,30,-10,50,70};
      System.out.println( LinearSearch01(arr,50));
      System.out.println( LinearSearch02(arr,500));
    }
}
