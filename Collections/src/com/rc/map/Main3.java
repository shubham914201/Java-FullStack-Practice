package com.rc.map;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Main3 {
      public static void main(String[] args) {
		TreeMap<Instagram,String> tm=new TreeMap<>();
		
		tm.put(new Instagram("shubham", 123,890), "shub@123");
		tm.put(new Instagram("qwe", 125,234), "qwe@987");
		tm.put(new Instagram("qwer",345,895), "561");
		
		Set<Map.Entry<Instagram, String>> s= tm.entrySet();
		
		for(Map.Entry<Instagram, String> entry : s)
				System.out.println(entry);
		
		
		}
}
