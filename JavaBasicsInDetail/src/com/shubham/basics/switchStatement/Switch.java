package com.shubham.basics.switchStatement;
import java.util.Scanner;
public class Switch{
    /**
     * @param args
     */
    public static void main(String args[]){
           Scanner sc=new Scanner(System.in);
            //  System.out.print("enter fruit: ") ;
        //   String fruit=sc.next();
        // if(str.equals("mango")){
            //    System.out.println("king of fruit") ;
            // }
            // if(str.equals("apple")){
            //    System.out.println("red clr fruit") ;
            // }
            // if(str.equals("grapes")){
            //     System.out.println("green clr fruit") ;
            // }
            // if(str=="watermelon"){
            //    System.out.println("king of fruit") ;
            // }
            // if(str=="pineapple"){
            //    System.out.println("king of fruit") ;
            // }
            /* switch (fruit) {
                case "apple" -> System.out.println("red clr fruit") ;
                case "grapes" -> System.out.println("green clr fruit") ;
                case "watermelon" -> System.out.println("water fruit") ;
                case "orange" -> System.out.println("orange clr fruit") ;
               // default -> System.out.println("invalid value") ;
            } */

                int day=sc.nextInt();

                /* switch (day){
                    case 1 -> System.out.println("Monday") ; 
                    case 3 -> System.out.println("Wednesday") ; 
                    case 4 -> System.out.println("Thrusday") ; 
                    case 5 -> System.out.println("Friday") ; 
                    case 6 -> System.out.println("Saturday") ;
                    case 7 -> System.out.println("Sunday") ; 
                } */
               
                    switch (day){
                    case 1 :
                    case 2:
                    case 3 :
                    case 4: 
                    case 5:
                        System.out.println("Weekday");
                        break;
                    case 6 :
                    case 7 :
                        System.out.println("Weekend");
                          break;
              /* switch (day) {
                case 1,2,3,4,5 -> System.out.println("Weekday");
                case 6,7 -> System.out.println("Weekend");
              } */
    }
}
}
