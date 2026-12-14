package com.shubham.practice;

public class QueTwelve {
    public static void main(String[] args) {
      for(char i='A';i<'Z';i++){
        System.out.print(i+"="+(int)i+" ");
      }
      System.out.println();
      for(int i=0;i<128;i++){
        System.out.println((char)i+"="+i+" ");
      }
    }
}
