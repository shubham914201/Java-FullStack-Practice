package com.shubham.basics.Leetcode.Strings;

import java.util.HashMap;
import java.util.Map;

public class QueOneAlt2 {
    public static void main(String[] args) {
        String s="shubb";

        Map<Character,Integer> hm=new HashMap<>();

        for(char c:s.toCharArray()){
            hm.put(c,hm.getOrDefault(c,0)+1);
        }

          for(Map.Entry<Character,Integer> entries:hm.entrySet()){
            System.out.println(entries.getKey()+"->"+entries.getValue());
          }
    }
}
