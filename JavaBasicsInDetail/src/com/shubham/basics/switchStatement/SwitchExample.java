package com.shubham.basics.switchStatement;

import java.util.Scanner;

public class SwitchExample {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int empId=sc.nextInt();
        String department=sc.next();
        /* switch(empId){
            case 1: System.out.println("kunal kushwa");
            break;
            case 2: System.out.println("shubham kumar");
            break;
            case 3: 
            // {
            System.out.println("Emp number 3");

            switch (department) {
                case "IT": System.out.println("IT department" );
                break;
                case "Management": System.out.println("Management department");
                break;
                default: System.out.println("No department");
                   
            }

        // }
        break;
        default : System.out.println("Enter correct empId");
        } */


     /*     switch(empId){
            case 1: System.out.println("kunal kushwa");
            break;
            case 2: System.out.println("shubham kumar");
            break;
            case 3: 
            // {
            System.out.println("Emp number 3");

            switch (department) {
                case "IT": System.out.println("IT department" );
                break;
                case "Management": System.out.println("Management department");
                break;
                default: System.out.println("No department");
                   
            }

        // }
        break;
        default : System.out.println("Enter correct empId");
        }  */
             /* Better way to write */
         switch(empId){
            case 1 -> System.out.println("kunal kushwa");
            case 2 -> System.out.println("shubham kumar");
            case 3 -> 
            {
            System.out.println("Emp number 3");

                switch (department) {
                    case "IT" -> System.out.println("IT department" );
                    case "Management" -> System.out.println("Management department");
                    default -> System.out.println("No department");
                }
        }
        default -> System.out.println("Enter correct empId");
        }
    }
}
