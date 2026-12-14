package com.rc.wrapperclassexample;

public class ExampleThree {
      public static void main(String[] args) {
		  // Character --> char        //implicitly
    	  
    	  Character ch1='a';
    	  char ch2;
    	  ch2=ch1;                  //AutoUnBoxing - compiler
    	  System.out.println(ch1.toString());
    	  System.out.println(ch2);
    	  
    	  // Float - float          //explicitly
    	  Float f1=25.5f;
    	  float f2;
    	  f2 =f1.floatValue();     //  UnBoxing - Programmer
    	  System.out.println(f1.toString());
    	  System.out.println(f2);
	}
}
