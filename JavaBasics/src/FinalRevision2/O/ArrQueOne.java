package FinalRevision2.O;
import java.util.Arrays;
public class ArrQueOne {
	
	public static int smallest(int arr[]) {
		int smallest=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		
		return smallest;
		
	}
	public static void main(String[] args) {
		int arr[]= {2,1,3,5,9};
//		Arrays.sort(arr);
//		System.out.println("smallest ele: "+arr[0]);
		System.out.println(smallest(arr));
		
		
		
	}
}
