package com.shubham.basics.Leetcode.Strings;

public class QueOne {
    public static void main(String[] args) {
        // shubham
        String s="shubham";
        char ch[]=s.toCharArray();
        boolean vis[]=new boolean[s.length()];
        for(int i=0;i<ch.length;i++){
              if(vis[i])continue;

              int cnt=1;
              for(int j=i+1;j<ch.length;j++){
                   if(ch[i]==ch[j]){
                    cnt++;
                    vis[j]=true;
                   }
                   
              }
              System.out.println(ch[i]+" :"+cnt);
        }
    }
}