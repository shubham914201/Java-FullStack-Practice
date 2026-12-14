package com.shubham.basics.LambdaMaster;

import java.util.HashMap;

public class QueOne {
    public static void main(String[] args) {
        String s="ssshubham";
        char ch[]=s.toCharArray();
        
        // HashMap<Character, Integer> m=new HashMap<>();
        //   int i=0; int j=ch.length; int cnt=0;
        //   while(i<j){
        //       m.put(s.charAt(i), cnt++);
        //   }

        //   System.out.println(m.get(0));
         
         //0 -> a=97-97=0, 1->b=98-97=1, 2-> c
                //   0=97-97 }->a = 97  (int)a - 97   <-char

                int ch1[]=new int[26];  // 1->b

                
                for(int i=0;i<ch.length;i++){
                    char ch2=ch[i];  int pos=ch2-97;   
                    ch1[pos]++;
                }

                for(int i=0;i<ch1.length;i++){
                    if(ch1[i]!=0){
                        System.out.println((char)(i+97)+"->"+ch1[i]);
                    }
                }
        

    // 0,1,1,2,3  , a=7;
    //   int a=7;
    //   int n1=0;
    //   int n2=1;
    //   int n3;


    //   System.out.print(n1+" "+n2+" ");
    //   while(a-2>0){
    //     n3=n1+n2;
    //     n1=n2;

    //     n2=n3;
    //     System.out.print(n3+" ");
    //     a--;
      }
    }
