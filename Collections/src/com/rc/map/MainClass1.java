package com.rc.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MainClass1 {
      public static void main(String[] args) {
		HashMap<Employee, String> hm=new HashMap<Employee, String>();
		
		hm.put(new Employee(101,"shubham kr", 450000.0), "developer");
		hm.put(new Employee(102,"depeek kr", 550000.0), "tester");
		hm.put(new Employee(103,"gullu kr", 75000.0), "devops");

          Set<Map.Entry<Employee, String>> entry=hm.entrySet();
          
          for(Map.Entry<Employee,String> e: entry) {
        	  System.out.println(e.getKey()+" "+e.getValue());
          }
      }
}
