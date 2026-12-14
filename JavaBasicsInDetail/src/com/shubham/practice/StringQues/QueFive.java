package com.shubham.practice.StringQues;

import java.util.HashMap;

public class QueFive {
     public static void main(String[] args) {
		String str="java is easy java is powerfull";
		
		String words[]=str.split("\\s+");
		
		HashMap<String, Integer> hm=new HashMap<>();
		
		for(String word: words) {
		hm.put(word, hm.getOrDefault(word,0)+1);
		
		}
		
		System.out.println(hm);
		
	}
}
