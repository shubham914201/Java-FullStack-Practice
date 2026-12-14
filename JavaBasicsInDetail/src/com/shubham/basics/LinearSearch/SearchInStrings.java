package com.shubham.basics.LinearSearch;

import java.util.Arrays;

public class SearchInStrings {
    public static void main(String[] args) {
        String name="Shubham Kumar";
        char target='a';

        System.out.println(Search(name, target));
        System.out.println(search02(name, target));
        System.out.println((Arrays.toString(name.toCharArray())));
    }

    static boolean search02(String str, char target){
        if(str.length()==0){
            return false;
        }

        for(char ch:str.toCharArray()){
            if(ch==target){
             return true;
            }
        }
        System.out.println();
        return false;
    }
    static boolean Search(String str, char target){
        if(str.length()==0){
            return false;
        }

        for(int i=0;i<str.length();i++){
            if(target==str.charAt(i)){
                return true;
            }
        }
        return false;
    }
}
