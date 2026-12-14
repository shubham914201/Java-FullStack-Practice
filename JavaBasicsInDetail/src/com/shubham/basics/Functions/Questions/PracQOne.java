package com.shubham.basics.Functions.Questions;

public class PracQOne {
    public static void main(String[] args) {
       /*  int a=5; int b=7; boolean res=a++<++b && ++a!=a--;

        System.out.println(a);
        System.out.println(b);
        System.out.println(res); */

        // int i=10, j=12; boolean res=i--<=--j || --i>j--;
        // System.out.println(i);
        // System.out.println(j);
        // System.out.println(res);
          int x=001;
          String str = String.format("%03d", x);
          /* String str= ""+x; */
          /* str=Integer.toString(x); */ int cnt=0;

          for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=0){
               cnt++;
            }
          }
           String res= cnt==1 ? "single digit":"not sinlge digit";

           System.out.println(res);
        
    }
}
