package com.shubham.basics.Functions.Methods;

public class Greeting {
    public static void main(String[] args) {
        System.out.println(greeting());
        String name="Shubham";
        System.out.println(myGreet(name));
    }

       static String greeting(){
              return "Hello World";
        }

        static String myGreet(String name){
                String message= "hello "+ name;
                return message;
        } 
}
