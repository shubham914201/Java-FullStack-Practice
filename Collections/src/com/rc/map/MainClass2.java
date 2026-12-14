package com.rc.map;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class MainClass2 {
       public static void main(String[] args) {
		TreeMap<Bike, Integer> tr=new TreeMap<>();
		
		tr.put(new Bike(1234, " abc", "black"), 2023);
		tr.put(new Bike(1235, " xyz", "blue"), 2023);
		tr.put(new Bike(1234, " qwe", "red"), 2023);
		
		Set<Map.Entry<Bike, Integer>> s=tr.entrySet();
		
		for(Map.entry(Bike,Integer)e:s) {
			System.out.println(e.getKey()+" "+e.getValue());
		}
	}
}
