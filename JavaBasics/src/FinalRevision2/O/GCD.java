package FinalRevision2.O;

import java.util.Scanner;
public class GCD {
	public static int Gcd(int min,int max) {
		int rem=max%min;
		if(rem!=0) {
			return Gcd(rem,min);
		}else if(rem==0) {
			return min;
		}
		return -1;
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	int b=sc.nextInt();
	int min=Math.min(a, b);
	int max=Math.max(a, b);
	System.out.println(Gcd(min,max));
}
}
