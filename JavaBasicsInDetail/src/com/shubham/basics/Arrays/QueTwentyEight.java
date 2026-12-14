package com.shubham.basics.Arrays;
import java.util.ArrayList;
public class QueTwentyEight {
    public static void main(String[] args) {
        ArrayList<Integer> lst=new ArrayList<Integer>();

        lst.add(10);
        lst.add(20);
        lst.add(30);
        lst.add(40);
        lst.add(50);

        System.out.println(lst);
        System.out.println(lst.get(0));
        lst.set(0,90);
        System.out.println(lst);
        lst.remove(4);
        System.out.println(lst);
        System.out.println(lst.size());
        System.out.println(lst.isEmpty());
        lst.removeAll(lst);
        System.out.println(lst);
    }
}
