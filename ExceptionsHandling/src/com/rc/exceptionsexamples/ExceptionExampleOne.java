package com.rc.exceptionsexamples;

import java.io.FileNotFoundException;

public class ExceptionExampleOne {
    public static void main(String[] args) {
    	try {
		   m1();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
	}
    
    public static void m1() throws FileNotFoundException {
    	throw new FileNotFoundException("file6.txt"); 
    }
}
