package com.rc.assignment02;

public class Battery {
        String type;
        int cap;
        
        public Battery(String type, int cap) {
        	this.type=type;
        	this.cap=cap;
        }
        
        public void display() {
        	System.out.println(this.type+" battery of capacity "+cap+" is charging.");
        }
}
