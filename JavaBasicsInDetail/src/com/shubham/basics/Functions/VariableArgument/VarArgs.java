package com.shubham.basics.Functions.VariableArgument;

import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(1,2,3,4,5,6,7 );
        multiple(1,2, "ram", "sita");
    }
    
    public static void multiple(int a, int b, String ...v){

        System.out.println("a:"+a+" b:"+b+" values:"+Arrays.toString(v));

    }
    public static void fun(int ...V){

        System.out.println(Arrays.toString(V));
         

    }
}
