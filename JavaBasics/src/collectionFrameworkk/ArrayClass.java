package collectionFrameworkk;

import java.util.Arrays;

public class ArrayClass {
public static void main(String[] args) {
	int numbers[]={1,2,3,4,5,6,7,8,9,10};
	
	System.out.println(Arrays.binarySearch(numbers,4));
	
	Integer num[]= {1,3,2,5,4};
	Arrays.sort(num);
	
//	Arrays.fill(num,12);
	
	for(int i : num) {
	System.out.print(i+" ");
	}
	
//	There is also a equals method of arrays -> Arrays.equals(arr1,arr2); 
}
}
