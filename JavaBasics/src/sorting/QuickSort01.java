package sorting;
import java.util.Vector;
public class QuickSort01 {
	public static int partition(Vector<Integer> arr,int low, int high) {
		int pivot=arr.get(low);
		int i=low;
		int j=high;
		while(i<j) {
			while(arr.get(i)<=pivot && i<=high-1) {
				i++;
			}
			while(arr.get(j)>=pivot&&j>=low+1) {
				j--;
			}
			if(i<j) {
				int t=arr.get(i);
				arr.set(i,arr.get(j));
				arr.set(j,t);
			}
		}
				int t=arr.get(low);
				arr.set(low,arr.get(j));
				arr.set(j,t);
				
				return j;
	}
	public static void qs(Vector<Integer> arr,int low, int high){
		if(low<high) {
			int pIndex=partition(arr,low,high);
			qs(arr,low,pIndex-1);
			qs(arr,pIndex+1,high);
		}
	}
		
   public static Vector<Integer> quickSort(Vector<Integer> arr) {
	qs(arr,0,arr.size()-1);
	return arr;
	}
   public static void main(String[] args) {
	Vector<Integer> arr=new Vector<>();
	       arr.add(10);
	       arr.add(7);
	       arr.add(8);
	       arr.add(9);
	       arr.add(1);
	       arr.add(5);
	       
	       System.out.println("original arr"+arr);
	       System.out.println("sorted arr"+quickSort(arr));
}
}

