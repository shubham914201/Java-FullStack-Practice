package com.rc.streamapi;

import java.util.Arrays;
import java.util.List;

public class StreamAPIpgm {
     public static void main(String[] args) {
		List<Integer>  lst=Arrays.asList(15, 20,70,80,90);
		
		for(Integer a:lst) {
			if(a>70) {
				System.out.print(a+" ");
			}
		}
	}
}
