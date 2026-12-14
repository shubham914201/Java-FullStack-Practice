package com.rc.wrapperclassexample;

public class ExampleFour {
  public static void main(String[] args) {
	Object o='a';
	
    int res=(int)(char)(Character)o;
    System.out.println(res);
    
    int res1=(char)o;
    System.out.println(res1);
}
}
