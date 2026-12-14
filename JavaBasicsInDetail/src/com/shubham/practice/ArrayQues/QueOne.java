package com.shubham.practice.ArrayQues;
import java.util.ArrayList;
public class QueOne {
    public static void main(String[] args) {
        ArrayList<Integer> lst= new ArrayList<Integer>();
        int arr[]={5,6,7,8,9,10};

        int arr2[]=new int[arr.length];

        for(int i=0;i<arr.length;i++){
            arr2[i]=arr[i];
            lst.add(arr[i]);
        }

        for(int i=0;i<arr.length;i++){
           
            System.out.print(arr2[i]+" ");
        }
          System.out.println();
        for(int i=0;i<arr.length;i++){
          System.out.print(lst.get(i)+" ");
        }
           System.out.println();
        for(int ele:lst){
            System.out.print(ele+" ");
        }
          System.out.println("4th");
        for(int ele1:arr2){
            System.out.print(ele1+" ");
        }
    }
}
