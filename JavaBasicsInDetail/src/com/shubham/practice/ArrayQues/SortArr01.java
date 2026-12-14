package com.shubham.practice.ArrayQues;
import java.util.Arrays;
import java.util.Collections;

public class SortArr01 {
    public static void main(String[] args) {
        // sorting using Collections

       String arr[]={"Mango","apple","Orange","Gauva","Papaya"};
       
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr,Collections.reverseOrder());

        System.out.println(Arrays.toString(arr));

        int arr1[]={5,3,7,2,8,9};
        // sorting using Arrays.sort() to sort  specified length of the arr.
        Arrays.sort(arr1, 2,arr1.length);
        System.out.println(Arrays.toString(arr1));
    }
}
