package com.shubham.practice;

public class QueSeven {
    public static void main(String[] args) {
        int x=1001; int x1=x;
        int rev=0;
        while(x>0){
            int rem=x%10;
            rev=rev*10+rem;
            x=x/10;
        }
         if(rev==x1){
            System.out.println(x1+" is a palindrome no");
         }else{
            System.out.println(x1+" is not a palindrome no");
         }

         String s="level";
         int lst=s.length()-1;
         
         int str=0;
         while(lst>=str){  
            if(s.charAt(str)!=s.charAt(lst)){
                System.out.println("not palindrome");
                break;
            }
             lst--;
             str++;
         }       //2 , 2

         System.out.println("palindrom");

    }
}
