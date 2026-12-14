package sorting;
import java.util.Vector;

public class MergeSort {
	public static void merge(Vector<Integer>arr,int low,int mid,int high){
		Vector<Integer>temp=new Vector<>();
		//[low -- mid]
		//[mid+1 -- high]
		int left=low;
		int right=mid+1;
		while(left<=mid && right<=high) {
			if(arr.get(left)<arr.get(right)) {
				temp.add(arr.get(left));
				left++;
			}else {
				temp.add(arr.get(right));
				right++;
			}
		}
		while(left<=mid){
			temp.add(arr.get(left));
			left++;
		}
		while(right<=high) {
			temp.add(arr.get(right));
			right++;
		}
		  for (int i = low,j=0;i<= high; i++,j++) {
	            arr.set(i, temp.get(j));
	        }
	}
	public static void mS(Vector<Integer> arr,int low, int high) {
		if(low==high) {
			return;
		}
		int mid=(low+high)/2;
		mS(arr,low,mid);
		mS(arr,mid+1,high);
		merge(arr,low,mid,high);
	}
	public static void mergeSort(Vector<Integer> arr,int n) {
		mS(arr,0,n-1);
	}
    public static void main(String[] args) {
	   Vector<Integer> arr = new Vector<>();
       arr.add(38);
       arr.add(27);
       arr.add(43);
       arr.add(3);
       arr.add(9);
       arr.add(82);
       arr.add(10);

       System.out.println("Original Vector: " + arr);

       // Perform Merge Sort
       mergeSort(arr,arr.size());

       System.out.println("Sorted Vector: " + arr);
}
}
