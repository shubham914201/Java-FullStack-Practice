package com.shubham.basics.Leetcode.Strings;

public class QueOneAlt1 {
    public static void main(String[] args) {
        String s="shubham";  // a-a =0  b-a =1  c-a=3 cnt++, c-a=3-> cnt++1 [s h u b h a m]
        int ch[]= new int[26];

        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i); int pos=ch1-'a';

            ch[pos]++;
        }

        for(int j=0;j<ch.length;j++){
            if(ch[j]!=0){
              System.out.println((char)(j+'a')+ " :"+ch[j]);
            }
        }
    }
}
