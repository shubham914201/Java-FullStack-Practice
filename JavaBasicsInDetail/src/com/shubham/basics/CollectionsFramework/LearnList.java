package com.shubham.basics.CollectionsFramework;
import java.util.ArrayList;
import java.util.List;
public class LearnList {
    public static void main(String[] args) {
        List<Integer> lst=new ArrayList<>();
        List<Integer> lst2=new ArrayList<>();
        lst.add(10);
        lst.add(2);
        lst.add(3);

        lst2.add(1);
        lst2.add(2);
        lst2.add(3);
        // System.out.println(lst);
      /*  System.out.println(lst.size());
        System.out.println(lst.contains(10));
        lst.remove(0);
        System.out.println(lst);
        lst.remove(Integer.valueOf(30));
        System.out.println(lst);
         */
      //  lst.addAll(lst2);
      //    lst.removeAll(lst2);
        // lst.retainAll(lst2);

        // lst.clear();
      /*    Object a[]=lst.toArray();

          for(Object e:a){
            Integer temp=(Integer)e;
            System.out.print(temp+" ");
          }

           */
          System.out.println(lst);
          System.out.println(lst.get(0));
          lst.set(2, 300);
         
          System.out.println(lst);
           lst.add(2,1000);
           System.out.println(lst);
           lst.remove(0);
           System.out.println(lst);
          
      
       
    }
}
