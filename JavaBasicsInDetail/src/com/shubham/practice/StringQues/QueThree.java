package com.shubham.practice.StringQues;

public class QueThree {
    public static void main(String[] args) {
        String s=" a quick rwc aqs tree";
        int vcnt=0,ccnt=0; 
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                     vcnt++;
            }else if(s.charAt(i)!=' '){
                ccnt++;
            }
        }

        System.out.println("no of vowels: "+vcnt+" and no of consonant: "+ccnt);
    }
}
