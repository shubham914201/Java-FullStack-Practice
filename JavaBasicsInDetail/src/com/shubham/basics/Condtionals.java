package com.shubham.basics;

public class Condtionals {
/* syntax of if statement :
   if(boolean expression T or f){
        
         body
   
   }
    else{
        do this
        
        }     
   
   */
       public static void main(String[] args) {
        
         int salary=25000;
      /*  if(salary>10000){
            salary+=2000;
        }else{
            salary+=1000;
        }

        System.out.println(salary);
 */

        /* Multiple if-else statement  */

        if(salary>30000){
            salary+=2000;
        } else if(salary>20000){
            salary+=3000;
        }else{
            salary+=1000;
        }

        System.out.println(salary);
    }

    }