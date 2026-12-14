package com.shubham.basics.Functions.BlockScope;

public class blockScope {

    public static void main(String[] args) {
          int a=10;
          int b=20;
          String  str ="kunal";
          { 
           /* int  a=100;     already intialized in  outside block in same main() method  */ 
            System.out.println(a);

            a=100; /* reassign is possible */

            int c=99;  //value initalized in this block will remain in this block.
                
            System.out.println(c);
            str="rahul";
            System.out.println(str);
       


          }
          /* c=100; not possible because its outside the block  */
          int c=100;
          System.out.println(c);

          System.out.println(str);
          /* System.out.println(c);     can not be used outside the block*/


        for(int i=0;i<10;i++){
            System.out.println(i);   // scope of 'i' is in only this block 
            int num=90;
        }

        // System.out.println(i);  not possible because i is defined in for() loop block only
    }


    static void random(){

    }
  

}
