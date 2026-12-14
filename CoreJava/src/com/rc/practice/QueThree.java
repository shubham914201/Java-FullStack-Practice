package com.rc.practice;

public class QueThree {
    int a,b;
    
    public void val(int a, int b) {
    	this.a=a;
    	this.b=b;
    	System.out.println(a+" "+b);
    }
    
    public static void main(String[] args) {
    	QueThree v=new QueThree();
		v.val(10,20);
		
		
	}
}
