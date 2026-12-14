package com.shubham.practice.MatrixProg;

public class QueOne {

    // note two matric are equal if their no of row and no of col are equal, corresponding values
    //  will equal  
    public static void main(String[] args) {
        int TwoDArr[][]={{1,2,3},
                       {4,5,6},
                       {7,8,9},
                        {10,11,12}};

        int TwoDArr1[][]={{2,4,6,8},
                       {8,10,12},
                       {14,16,18},
                        {20,22,24}};

        int TwoDArr2[][]={{1,2,3},
                       {4,5,6},
                       {7,8,9},
                        {10,11,12}};               
        boolean res=false;
         if(TwoDArr.length==TwoDArr2.length && TwoDArr[0].length==TwoDArr2[0].length){
                 res=true;
         }else{
            res=false;
         }
          for(int i=0;i<TwoDArr.length;i++){
            // for(int ele:TwoDArr[i]){
            //     System.out.print(ele+" ");
            // }
            // System.out.println();

            for(int j=0;j<TwoDArr[i].length;j++){
              //  System.out.print(TwoDArr[i][j]);
              //   System.out.print(TwoDArr[i][j]+TwoDArr1[i][j]+" ");
            //    System.out.print(TwoDArr[i][j]*TwoDArr1[i][j]+" ");
             //     System.out.print(TwoDArr1[i][j]-TwoDArr[i][j]+" ");
                 if(res==true){
                 if(TwoDArr[i][j]!=TwoDArr2[i][j]){
                    res=false;
                 }
                }
            }
           // System.out.println();
          }
          System.out.println(res);
    }
}
