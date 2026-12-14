package com.shubham.practice.NumberProgram;

public class QueEight {
    public static void main(String[] args) {
        int n=98345; String res=""; res=res+n; char ch[]=res.toCharArray();
        int s=0,e=ch.length-1;
        while(s<=e){
            char temp= ch[s];
            ch[s]=ch[e];
            ch[e]=temp;
            s++;
            e--;
        }

        for(char c:ch)
        System.out.print(c);
    }
}
