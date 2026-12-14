package sorting;
import java.util.Arrays;
public class QuickSort {
  public static int[] Partition(int a[],int s,int e) {
	  	int j=0;int p=0;
	  for(j=0;j<a.length;j++) {
	  if(a[s]<a[e]) {
		  p=a[s];
		  e--;
	  }else if(a[s]>a[e]) {
		  p=a[e];
		  int t=a[s];
		  a[s]=a[e];
		  a[e]=t;
		  s++;
	  }
	}
       return a;
  }
  public static void main(String[] args) {
	int arr[]= {24,9,29,14,19,27};
	int s=0;int e=arr.length-1;
	System.out.println(Arrays.toString(Partition(arr,s,e)));
}
}
