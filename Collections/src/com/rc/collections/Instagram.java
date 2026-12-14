package com.rc.collections;

import java.util.ArrayList;

public class Instagram implements Comparable<Instagram>{
      String usrname;
      String psw;
      
      public Instagram(String usrname, String psw) {
    	  this.usrname=usrname;
    	  this.psw=psw;
      }
      public static void main(String[] args) {
		ArrayList<Object> l=new ArrayList<Object>();
		
		l.add(new Instagram("Shubham", "shub@1234"));
		l.add(new Instagram("Gulshan", "gullu@1234"));
		
		
		System.out.println(l.get(0));
	}
      
      @Override
      public int compareTo(Instagram obj) {
          return this.usrname.compareTo(obj.usrname);
      }
      
      public String toString() {
    	  return "usrname: "+ usrname+" password: "+psw;
      }
}
