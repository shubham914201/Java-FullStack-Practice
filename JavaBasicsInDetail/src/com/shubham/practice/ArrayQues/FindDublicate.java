package com.shubham.practice.ArrayQues;

public class FindDublicate {
    public static void main(String[] args) {
        
     int arr[]={1,2,8,5,2,2,2,6,1};
        int fr[]=new int[arr.length];
        int visited=-1;

        for(int i=0;i<arr.length;i++){
            int cnt=1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    cnt++;
                    fr[j]=visited;
                }
            }
            if(fr[i]!=visited){
            fr[i]=cnt;
            }
        }

        for(int i = 0; i < fr.length; i++){  
            if(fr[i] != visited)  
                if(fr[i]>1){
                System.out.println("    " + arr[i] + "    |    " + fr[i]); 
                } 
        }  
        System.out.println("----------------------------------------");  
        
}
}
