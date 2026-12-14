package com.shubham.practice.ArrayQues;

public class QueThirtyThree {
    public static void main(String[] args) {
        int arr[]={10, 111, 1, 4, 7, 19};

        System.out.println(chkEven(arr));
    }
        public static int chkEven(int arr[]){
             int cnt=0;
            for(int num:arr){
                 if(even(num)){
                    cnt++;
                 }
            }

            return cnt;
            
         }

         public static boolean even(int num) {
                  
                 if(cntOfDgt(num)%2==0){
                       return true;
                 }
                 return false;
         }
         
         public static int cntOfDgt(int num) {
            int cnt=0; 
            
            if(num < 0){
                num=num*-1;
            }

            if(num==0){
                return 1;
            }
            while(num>0){
                 cnt++;
                 num=num/10;
                }

                return cnt;
            // return (int)(Math.log10(num)+1);
         }
}
