package com.shubham.basics.Functions.Methods;

import java.util.Scanner;

public class Sum {
    

    public  int sum(){
            //  int a=2,b=5;
Scanner sc=new Scanner(System.in);
            int a=sc.nextInt(), b=sc.nextInt();
          return a+b;

    }


    
    public static void main(String[] args) {
           
        Sum obj =new Sum();

          System.out.println("sum :"+ obj.sum());
    }
}
