package com.shubham.practice;

public class QueEleven {

    private String name;
    QueEleven(String name){
        this.name=name;
    }
    public static void main(String[] args) {
    int  a=100,b=200;
    QueEleven p1=new QueEleven("shubham");
    QueEleven p2=new QueEleven("shubham");
    System.out.println(p1.equals(p2)+" ");

    }
}
