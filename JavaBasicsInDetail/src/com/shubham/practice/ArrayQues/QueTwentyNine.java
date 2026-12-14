package com.shubham.practice.ArrayQues;
import java.util.LinkedList;
public class QueTwentyNine {
   public static void main(String[] args) {
    LinkedList<Integer> lst=new LinkedList<Integer>();

    lst.add(10);
    lst.add(20);
    lst.add(30);
    lst.add(40);
    lst.add(50);
    lst.add(60);

    System.out.println(lst);

    for(int ele : lst){
          System.out.print(ele+"->");
    }
    System.out.println("null");
    lst.remove(0);
    System.out.println(lst);
   }
}
