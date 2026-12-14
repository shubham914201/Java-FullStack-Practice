package com.shubham.practice.ArrayQues;

import java.util.Arrays;

public class QueThirtyOne {
       public static void main(String[] args) {
        int arr2D[][]={{1, 2, 3},
                        {4, 5, 6},
                       {7, 8, 9}};
        int target=9;

        System.out.println(Arrays.toString(search(arr2D,target)));
        //int arr1[]={1,2};
       }

       public static int[] search(int arr[][], int target){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(target==arr[i][j]){
                  return new int[]{i,j};
                }
            }
        }
             return new int[]{-1};
       }
}
