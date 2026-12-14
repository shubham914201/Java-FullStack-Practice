package com.rc.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamAPIpgmThree {
   public static void main(String[] args) {
//	List<Integer> a=Arrays.asList(1,2,3,4);
	
	/*
	a.stream()
	 .filter(m->m%2==0)
	 .map(n->n*n)
	 .limit(1)
	 .forEach(System.out::println);
	 */
	
	/* to find max 
	 
	int res= a.stream()
	 .max(Integer::compareTo)
	 .get();
	
	System.out.println(res);
	
	*/
	
	/*  sort in reverse order
	a.stream()
	 .sorted(Comparator.reverseOrder())
	 .forEach(System.out::print);
	 */
	/*
	List<String> s=Arrays.asList("hi", "welcome");
	
	    s.stream()
	     .map(String::toUpperCase)
	     .forEach(System.out::println);
	    */
	/*
	   int res1= a.stream()
         .max(Integer::compareTo)
         .get();
	    
	    System.out.println(res1);
	    
	    */
	
	/*
	                     a.stream()
                          .sorted(Comparator.reverseOrder())
                          .limit(1)
                          .forEach(System.out::println);
      */
	
	List<Integer> a1=Arrays.asList(10,20,30,40);
	            
                  a1.stream()
                    .sorted(Comparator.reverseOrder())
                    .limit(2)
                    .skip(1)
                    .forEach(System.out::println);
   }
}
