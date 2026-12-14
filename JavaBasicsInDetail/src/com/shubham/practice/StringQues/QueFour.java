package com.shubham.practice.StringQues;

import java.util.Arrays;

public class QueFour {


       // bubble sorting 
        public static char[] sort(char ch1[]){
            int n1=ch1.length;
            for(int i=n1-1;i>=1;i--){ 
             for(int j=0;j<i;j++){
                if(ch1[j]>ch1[j+1]){
                char temp=ch1[j];
                ch1[j]=ch1[j+1];
                ch1[j+1]=temp;
                }
             }

             
         }
         return ch1;
        }
    public static void main(String[] args) {
        String s="tria";
        String s1="integral";
        char ch1[]=s.toCharArray();
        char ch2[]=s1.toCharArray();
         ch1=sort(ch1);
         ch2=sort(ch2);
        
         int size1=ch1.length;
         int size2=ch2.length;
         boolean b=true;
        //  System.out.println(b);
         if(size1!=size2){
            b=false;
         }else{
              for(int i=0;i<s.length();i++){
            
                   if(ch1[i]!=ch2[i]){
                         b=false;
                         break;
                   }
                 }
              //   System.out.println(b);
           }
        //   System.out.println("the result is: ");
          System.out.println(b);
       
        }
       
}
