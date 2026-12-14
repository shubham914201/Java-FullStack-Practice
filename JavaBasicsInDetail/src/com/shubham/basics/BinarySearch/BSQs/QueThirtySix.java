package com.shubham.basics.BinarySearch.BSQs;

public class QueThirtySix {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("Tony");
        // sb.insert(0,'S');
        // System.out.println(sb);

        // sb.delete(0,1);
        // System.out.println(sb);

        // sb.append("Stark");
        // System.out.println(sb);
        
        // System.out.println(sb.length());

        for(int i=0;i<sb.length()/2;i++){
            int start=i; int end=sb.length()-1-i;

            char frontChar=sb.charAt(start);
            char backChar=sb.charAt(end);

            sb.setCharAt(start, backChar);
            sb.setCharAt(end, frontChar);

           
        }
         System.out.println(sb);
    }
}
