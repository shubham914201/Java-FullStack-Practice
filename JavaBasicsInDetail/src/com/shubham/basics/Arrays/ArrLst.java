package com.shubham.basics.Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrLst {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> lst=new ArrayList<>(10);

        // lst.add(10);
        // lst.add(11);
        // lst.add(12);
        // lst.add(13);
        // lst.add(14);

        for(int i=0;i<5;i++){
            lst.add(sc.nextInt());
        }

       
     //   System.out.println( lst.contains(10));
        lst.set(0,99);
        
        for(int i=0;i<5;i++){
            System.out.println(lst.get(i));  //here lst[index] will not work, we have to
                                             // use lst.get(index) to get element
        }
        lst.remove(2);

        System.out.println(lst);
      //  System.out.println( lst.contains(10));
    }
}
