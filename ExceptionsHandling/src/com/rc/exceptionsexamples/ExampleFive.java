package com.rc.exceptionsexamples;

import java.io.FileNotFoundException;

public class ExampleFive {
    public static void main(String[] args) {
		try {
			m1();
		}catch(Exception e) {
			System.out.println("excp handled..");
		}
	}
    
    public static void m1() throws FileNotFoundException{
    	m2();
    }
    
    public static void m2() throws NullPointerException{
        throw new NullPointerException();
    }
}
