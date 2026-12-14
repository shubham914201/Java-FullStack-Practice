package com.rc.exceptionsexamples;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExceptionExample {
	
	//  checked exception
     public static void main(String[] args) {
    	 
    	 try {
    		 
		     FileInputStream ip=new FileInputStream("file2.txt");
		     
    	    }
    	catch(FileNotFoundException e) 
    	    {
//    		 System.out.println(e.getMessage());
    		e.printStackTrace();
    	    }
	}
}
