package sorting;
public class BubbleSort {
public static void main(String[] args) {
	int arr[]={1,5,2,6,10}; 
	int i,j,key;
	for(i=1;i<arr.length;i++){
		key=arr[i];
		while(i>-1&&key<arr[i-1]) {
			arr[i]=arr[i-1];
			i--;
		}
		arr[i-1]=key;
	}
	for(i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
}
}
