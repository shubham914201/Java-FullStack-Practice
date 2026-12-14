package sorting;
import java.util.Arrays;
public class BubbleSort01 {
public static void main(String[] args) {
	int arr[]= {9,13,20,24,46,52};
	int n=arr.length; int didSwap=0;
	for(int i=n-1;i>0;i--) {
		for(int j=0;j<=i-1;j++){
			if(arr[j]>arr[j+1]) {
				int t=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=t;
				didSwap=1;
			}
		}
		if(didSwap==0) {
			break;
		}
		System.out.println("runs");
	}
	System.out.println(Arrays.toString(arr));
}
}
