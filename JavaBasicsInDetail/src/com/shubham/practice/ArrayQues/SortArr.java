package com.shubham.practice.ArrayQues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class SortArr {
    public static void main(String[] args) {
        Integer arr[]={5,1,2,6,7};
        List<Integer> lst=Arrays.asList(arr);
        //  lst.add(5);
        //   lst.add(1);
        //    lst.add(2);
        //     lst.add(6);
        //      lst.add(7);
             int total=arr.length;
             Collections.sort(lst);

             System.out.println(lst.get(total-3));
             System.out.println(lst.get(total-2));
             

             Integer arr1[]={5,1,2,6,7};
             Arrays.sort(arr1,Collections.reverseOrder());
             System.out.println(Arrays.toString(arr1));
    }
}
