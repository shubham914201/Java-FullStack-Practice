package FinalRevision2.O;
import java.util.*;
public class Fibo {
	public static int maxFibo(int a3,int n,int arr[]) {
		int cnt=0; 
		if(a3==arr[0]+arr[1]) {
			cnt++;
		}else if(arr[3]==arr[1]+a3) {
			cnt++;
		}else if(arr[4]==a3+arr[3]) {
			cnt++;
		}
		return cnt;
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int a3=sc.nextInt();
	int n=sc.nextInt();
	int cnt1=1;
	while(cnt1<=n) {
	int arr[]=new int[4];
	for(int i=0;i<arr.length;i++) {
	arr[i]=sc.nextInt();
	}
	cnt1++;
	System.out.println(maxFibo(a3,n,arr));
	}
}
}


