package com.rc.assignment;

public class Engine {
         String type;
         int cc;
         
         Engine(String type, int cc){
        	 this.type=type;
        	 this.cc=cc;
         }

		void changeOil() {
			System.out.println("oil changed");
		}
}
