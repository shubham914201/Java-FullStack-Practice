package com.shubham.basics.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Arr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int arr[]=new int[5];
         arr[0]=1;
         System.out.println(arr[0]);

        // for(int i=1;i<=5;i++){
        //   arr[i-1]=i;
        // }

        //  for(int i=1;i<=5;i++){
        //   System.out.print(arr[i-1]+" ");
        // }
        // System.out.println(Arrays.toString(arr));

    String str[]=new String[5];
          str[0]="ram";
    System.out.println(str[0]);
      for(int i=0;i<5;i++){
             str[i]=sc.next();
      }
      
      System.out.println(Arrays.toString(str));

      str[1]="ram";
     

       System.out.println(Arrays.toString(str));
        String str1[]=str;
      str1[2]="shyam";
       System.out.println(Arrays.toString(str1));
       System.out.println(Arrays.toString(str));
    
}
}


