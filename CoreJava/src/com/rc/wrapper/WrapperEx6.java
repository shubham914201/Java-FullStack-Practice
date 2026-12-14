package com.rc.wrapper;

public class WrapperEx6 {
    public static void main(String[] args) {
		Object O1=m1();
		System.out.println(O1);
		Object O2=m2();
		System.out.println(O2);
	}
    
    public static Integer m1() {
    	return 10;
    }
    
    public static Object m2() {
    	return 10;
    }
    
    public static Object m3() {
    	return 97.0;
    }
    
    public static Object m4() {
    	return 'a';
    }
    
}
