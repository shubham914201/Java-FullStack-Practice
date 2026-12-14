package FinalRevision2.O;

import java.util.Arrays;

public class K_Rotate {
	
	public static void k_Rotate(int k,int arr[]) {
		int n=arr.length;
//		reverse(arr,0,n-1);
//		reverse(arr,0,k-1);
//		reverse(arr,k,n-1);
		reverse(arr,0,k-1);
		reverse(arr,k,n-1);
		reverse(arr,0,n-1);
	}
	public static void reverse(int arr[],int start,int end) {
		while(start<=end) {
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}
	}
public static void main(String[] args) {
	int arr[]= {1,2,3,4,5};
	int k=2;
	k_Rotate(k,arr);
	System.out.println(Arrays.toString(arr));
}
}
