package com.shubham.practice.ArrayQues;

public class QueThirtyTwo {
    public static void main(String[] args) {
        int arr2D[][]={{1,2,3},{4,5,6},{7,8,9,10}};

        System.out.println(minm(arr2D));
    }
    public static int minm(int arr2D[][]){
        int max=arr2D[0][0];
          for(int i=0;i<arr2D.length;i++){
            for(int j=0;j<arr2D[i].length;j++){  // i -- as it will traverse for particular
                                                 // length of each row
                  if(arr2D[i][j]>max){
                    max=arr2D[i][j];
                  }
            }
          }
          return max;
    } 
}
