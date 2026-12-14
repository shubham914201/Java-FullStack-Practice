package com.rc.patternprogramming;

public class WindowSumProb {
       public static void main(String[] args) {
		int windowsum=0; int k=4;
		int nums[]= {2,1,3,5,1,6};
		
		for(int i=0;i<k;i++) {
			windowsum+=nums[i];
		}
		int maxsum=windowsum;
		for(int i=k;i<nums.length;i++) {
			windowsum+=nums[i];
			windowsum-=nums[i-k];
			
			
		}
		if(windowsum>maxsum) {
			maxsum=windowsum;
		}
		System.out.println(maxsum);
	}
}
