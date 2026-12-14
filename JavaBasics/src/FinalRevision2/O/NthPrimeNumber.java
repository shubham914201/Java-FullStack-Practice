package FinalRevision2.O;

import java.util.Scanner;

public class NthPrimeNumber {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter value of n :");
	int n=sc.nextInt();//5
	int cnt=0;
	int i;
	int num=1;
	while(cnt<n) { // 0<5
		num=num+1;
		for(i=2;i<=num;i++) {
			if(num%i==0) {
				break;
			}
		}
			if(num==i) {
				cnt++;
			}
		}
	System.out.println("The "+n+"th prime is "+num);
}
}
