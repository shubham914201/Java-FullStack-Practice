package com.rc.patternprogramming;

public class QueTen {
   public static void main(String[] args) {
	int arr[]= {2,3,4,5,9,10,12,50};
	int evenSum=0;
	int oddSum=0;
	for(int ele:arr) {
		if(ele%2==0) {
			evenSum+=ele;
		}else {
			oddSum+=ele;
		}
	}
	System.out.println("evenSum: "+evenSum+" oddSum: "+oddSum);
	
	System.out.println();
	System.out.println();
	//2  ele in reverse order
	System.out.println("arr ele in reverse order: ");
	for(int i=arr.length-1;i>=0;i--) {
		System.out.print(arr[i]+" ");
	}
	 
	System.out.println();
	System.out.println();
	// 3 neg, pos nos in an arr
	
	int arr1[]= {1,2,-5,-7,-8,10,-50,-60,-1};
	int cntNeg=0; int cntPos=0;
	
	System.out.println("cnt of pos, neg nos: ");
	for(int ele:arr1) {
		if(ele<0) {
			cntNeg++;
		}else {
			cntPos++;
		}
	}
	System.out.println("cntPos: "+cntPos+" cntNeg: "+cntNeg);
	System.out.println();
	System.out.println();
	
	
	//4 cnt no of zeros
	int arr2[]= {1,2,8,0,7,0};
	int zerosCnt=0;
	for(int ele:arr2) {
		if(ele==0) {
			zerosCnt++;
		}
	}
	
	System.out.println("zerosCnt: "+zerosCnt);
	
	
	
}
}
