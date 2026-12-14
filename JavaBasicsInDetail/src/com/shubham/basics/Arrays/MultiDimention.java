package com.shubham.basics.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimention {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*
        1 2 3
        4 5 6
        7 8 9
         */
        

        // int [][] arr2D={
        //       {1,2,3},
        //       {4,5},
        //       {6,7,8,9}
        // };
           
        int [][]arr2D=new int[3][];

        // taking input col from user
          for(int r=0;r<arr2D.length; r++){

            int c=sc.nextInt();

            arr2D[r]= new int[c];
        }



        for(int r=0;r<arr2D.length; r++){

            for(int c=0;c<arr2D[r].length;c++){
                arr2D[r][c]=sc.nextInt();
            }
        }

        for(int r=0;r<arr2D.length; r++){
            // for(int c=0;c<arr2D[r].length;c++){
            //     System.out.print(arr2D[r][c]);
            // }
            System.out.println(Arrays.toString(arr2D[r]));
            System.out.println();
        }

        for(int[]a : arr2D){
            System.out.println(Arrays.toString(a));
        }

        System.out.println(Arrays.deepToString(arr2D));
    }
}
