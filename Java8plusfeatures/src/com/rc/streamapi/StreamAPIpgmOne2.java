package com.rc.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIpgmOne2 {
   public static void main(String[] args) {
	List<Integer> marks=Arrays.asList(10,20,30,100,95);
	List<Integer> m1=marks.stream().  //process
//	filter(m->m>70). // filter
//	sorted().
//	limit(2).
			map(m->m*m).
			filter(s->s%2==0).
//	forEach(System.out::println);
	collect(Collectors.toList());   //print it
	
	System.out.println(m1);
	
	
	
}
}
