package sorting;
public class SelectionSortOne {
   public static void main(String[] args) {
	int arr[]= {1,9,2,4,10}; int mini;
	for(int i=0;i<arr.length-1;i++) {
		mini=i;
		for(int j=i;j<arr.length;j++) {
			if(arr[j]<arr[mini]) {
				mini=j;
			}
		}
		    int temp=arr[i];
		    arr[i]=arr[mini];
		    arr[mini]=temp;
	}
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
}
}
