package com.shubham.practice.NumberProgram;

public class QueTen {

    public static void main(String[] args) {
        int n=2025; int orgNo=n; int cnt=0;String str=""; str+=n; 
        while(n>0){
          cnt++;
          n/=10;

         }
         String n1="",n2="";
         
            if(cnt%2==0){
                 for(int i=0;i<cnt;i++){
                        if(i<cnt/2){
                            n1+=str.charAt(i);
                        }
                        else{
                            n2+=str.charAt(i);
                        }
                 }
            }
         int n3=Integer.parseInt(n1);
         int n4=Integer.parseInt(n2);
          System.out.println(n3+" "+n4);
         int s=n3+n4;
         int sq=s*s;
         if(sq==orgNo){
            System.out.println("tech no");
         }
    }
    
}
