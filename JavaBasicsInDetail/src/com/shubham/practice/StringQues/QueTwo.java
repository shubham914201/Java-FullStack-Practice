package com.shubham.practice.StringQues;

public class QueTwo {
  
    public static void main(String[] args) {
        String s="are, u ? rohan's - ! sister. ";
          int cnt=0;
        for(int i=0;i<s.length();i++){
                     if(s.charAt(i) == '!' || s.charAt(i) == ',' || s.charAt(i) == ';' ||
                      s.charAt(i) == '.' ||  s.charAt(i) == '?' || s.charAt(i) == '-' ||    
                   s.charAt(i) == '\'' || s.charAt(i) == '\"' || s.charAt(i) == ':'){

                       cnt++;
}
        }
        System.out.println(cnt);
    }

}
