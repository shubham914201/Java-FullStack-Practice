package com.shubham.basics.Arrays;

import java.util.ArrayList;
import java.util.Scanner;

class MultiArrLst{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        ArrayList<ArrayList<Integer>> lst=new ArrayList<ArrayList<Integer>>();

        // initialisation
        for(int i=0;i<3;i++){
            lst.add(new ArrayList<>());
        }

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
              lst.get(i).add(sc.nextInt());
            }
        }

       System.out.println(lst.get(1));
    }
}