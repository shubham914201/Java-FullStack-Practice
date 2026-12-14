package com.rc.patternprogramming;

public class Eleven {
public static void main(String[] args) {
	int arr[]= {10,23,4,5,78,2,1,0};
	
	System.out.println(secondSmallest(arr));
}

public static int secondSmallest(int arr[]) {
	int fsmall=arr[0]; int ssmall=0;
	
	for(int i=1;i<arr.length;i++) {
		if(arr[i]<fsmall) {
			ssmall=fsmall;
			fsmall=arr[i];
		}else if(arr[i]<ssmall && arr[i]!=fsmall) {
			ssmall=arr[i];
		}
	}
	  return ssmall;
}
}
