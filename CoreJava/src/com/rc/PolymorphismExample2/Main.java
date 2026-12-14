package com.rc.PolymorphismExample2;

public class Main {
    public static void main(String[] args) {
		accessObject(new EvCar());
	}
    
    public static void accessObject(Vechile v) {
    	v.start();
    	v.stop();
    }
}
