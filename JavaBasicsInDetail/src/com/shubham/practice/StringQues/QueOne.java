package com.shubham.practice.StringQues;

public class QueOne {
    public static void main(String[] args) {
        String s=" hare k r ";
         int cnt=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=' '){
                 cnt++;

            }
    }
    System.out.println(cnt);
}
}
