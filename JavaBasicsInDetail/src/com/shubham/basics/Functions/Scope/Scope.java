package com.shubham.basics.Functions.Scope;

import java.util.Scanner;


/* -------------       Scope in java   --------------------- */
public class Scope {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        int a=sc.nextInt();
        int b=sc.nextInt();

        swap(a, b);

         System.out.println("a: "+a+" b: "+b);
    }

    public static void swap(int a, int b){
            int temp=a;
            a=b;
            b=temp;

            // System.out.println("a: "+a+" b: "+b);
    }

  

/* here value of a and b are swaped and it changed in the swap() func or method only.
   but in main function, there is no change in original value of a and b.

   therefore, by this we can clearly understand that value a and b is changing in swap() func only,
    its( mean scope of changed value) scope is in only swap() func. 
*/

/*   ------------------------Some more examples----------------------------- */

public static void scopeExample(){

    int a=20;
    /* System.out.println(b);         dont print 'b' as its scope is only in scopeExample2()*/
}


public static void scopeExample2(){
    int b=21;

    /* System.out.println(a);   dont print 'a' as its scope is only in scopeExample()*/
}

}

